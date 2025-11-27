package com.train;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/fs")
public class BookingServlet extends HttpServlet {

	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();

		// --- Collect all parameters from form ---
		String passenger = req.getParameter("pname");
		String ageStr = req.getParameter("age");
		String phone = req.getParameter("phone");
		String train = req.getParameter("train");
		String numPassengerStr = req.getParameter("passengers");
		String source = req.getParameter("source");
		String destination = req.getParameter("destination");
		String gender = req.getParameter("gender");
		String classType = req.getParameter("classType");
		String seatType = req.getParameter("seatType");
		String[] facilities = req.getParameterValues("facility");

		// --- Handle missing or invalid numbers safely ---
		int age = 0;
		int numPassengers = 0;
		try {
			if (ageStr != null && !ageStr.isEmpty())
				age = Integer.parseInt(ageStr);
			if (numPassengerStr != null && !numPassengerStr.isEmpty())
				numPassengers = Integer.parseInt(numPassengerStr);
		} catch (NumberFormatException e) {
			pw.println("<h3 style='color:red;'>Invalid input for Age or Passengers!</h3>");
			req.getRequestDispatcher("register.html").include(req, res);
			return;
		}

		// --- Initialize ticket price and seat limits ---
		int pricePerTicket = 0;
		int maxSeats = 0;

		switch (classType) {
		case "General":
			pricePerTicket = 100;
			maxSeats = 100;
			break;

		case "Sleeper":
			pricePerTicket = 250;
			maxSeats = 72;
			break;

		case "3rd AC":
			pricePerTicket = 400;
			maxSeats = 72;
			break;

		case "2nd AC":
			pricePerTicket = 600;
			maxSeats = 54;
			break;

		case "1st AC":
			pricePerTicket = 1000;
			maxSeats = 24;
			break;

		default:
			pw.println("<h3 style='color:red;'>Invalid Class Type Selected!</h3>");
			req.getRequestDispatcher("register.html").include(req, res);
			return;
		}

		// --- Calculate total cost ---
		int totalPrice = pricePerTicket * numPassengers;

		// --- Generate random berth number based on class capacity ---
		Random rand = new Random();
		int berthNo = rand.nextInt(maxSeats) + 1; // random 1 to maxSeats

		// --- Display booking details in a formatted table ---
		pw.println("<html><head>");
		pw.println("<title>Booking Summary</title>");
		pw.println("<style>");
		pw.println("body { font-family: Poppins, sans-serif; background: #f2f2f2; }");
		pw.println(
				"table { border-collapse: collapse; margin: 40px auto; background: white; width: 70%; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }");
		pw.println("th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }");
		pw.println("th { background-color: #0984e3; color: white; }");
		pw.println("h2 { text-align: center; color: #0984e3; margin-top: 30px; }");
		pw.println("</style>");
		pw.println("</head><body>");

		pw.println("<h2>Train Ticket Booking Summary</h2>");
		pw.println("<table>");
		pw.println("<tr><th>Field</th><th>Details</th></tr>");
		pw.println("<tr><td>Passenger Name</td><td>" + passenger + "</td></tr>");
		pw.println("<tr><td>Age</td><td>" + age + "</td></tr>");
		pw.println("<tr><td>Phone Number</td><td>" + phone + "</td></tr>");
		pw.println("<tr><td>Train No/Name</td><td>" + train + "</td></tr>");
		pw.println("<tr><td>Number of Passengers</td><td>" + numPassengers + "</td></tr>");
		pw.println("<tr><td>Source</td><td>" + source + "</td></tr>");
		pw.println("<tr><td>Destination</td><td>" + destination + "</td></tr>");
		pw.println("<tr><td>Gender</td><td>" + gender + "</td></tr>");
		pw.println("<tr><td>Class Type</td><td>" + classType + "</td></tr>");
		pw.println("<tr><td>Seat Type</td><td>" + seatType + "</td></tr>");
		pw.println("<tr><td>Berth Allotted</td><td>" + berthNo + "</td></tr>");

		// --- Facilities section ---
		if (facilities != null && facilities.length > 0) {
			StringBuilder fac = new StringBuilder();
			for (String f : facilities)
				fac.append(f).append(", ");
			pw.println("<tr><td>Facilities</td><td>" + fac.toString().replaceAll(", $", "") + "</td></tr>");
		} else {
			pw.println("<tr><td>Facilities</td><td>None</td></tr>");
		}

		pw.println("<tr><td><b>Total Fare</b></td><td><b>" + totalPrice + "</b></td></tr>");
		pw.println("</table>");

		pw.println("<div style='text-align:center;'>");
		pw.println(
				"<a href='register.html' style='background:#0984e3; color:white; padding:10px 15px; border-radius:6px; text-decoration:none;'>Book Another Ticket</a>");
		pw.println("</div>");

		pw.println("</body></html>");
	}
}
import javax.swing.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class Book_Ticket {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Movie Ticket Booking");
        frame.setSize(650, 550);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Movie Ticket Booking");
        title.setBounds(220, 10, 200, 30);
        frame.add(title);

        // Movie
        JLabel movieLabel = new JLabel("Movie:");
        movieLabel.setBounds(40, 50, 100, 25);
        frame.add(movieLabel);

        String movies[] = {"Avengers", "Inception", "Interstellar", "Jawan"};
        JComboBox<String> movieBox = new JComboBox<>(movies);
        movieBox.setBounds(150, 50, 150, 25);
        frame.add(movieBox);

        // Show Time
        JLabel timeLabel = new JLabel("Show Time:");
        timeLabel.setBounds(40, 90, 100, 25);
        frame.add(timeLabel);

        String times[] = {"10:00 AM", "1:00 PM", "4:00 PM", "7:00 PM"};
        JComboBox<String> timeBox = new JComboBox<>(times);
        timeBox.setBounds(150, 90, 150, 25);
        frame.add(timeBox);

        // Day Dropdown
        JLabel dayLabel = new JLabel("Day:");
        dayLabel.setBounds(40, 130, 100, 25);
        frame.add(dayLabel);

        String days[] = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        JComboBox<String> dayBox = new JComboBox<>(days);
        dayBox.setBounds(150, 130, 150, 25);
        frame.add(dayBox);

        // Date Dropdown (Today + Next 6 days)
        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setBounds(40, 170, 100, 25);
        frame.add(dateLabel);

        String[] dateOptions = new String[7];
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        Calendar cal = Calendar.getInstance();
        for (int i = 0; i < 7; i++) {
            dateOptions[i] = sdf.format(cal.getTime());
            cal.add(Calendar.DAY_OF_MONTH, 1);
        }

        JComboBox<String> dateBox = new JComboBox<>(dateOptions);
        dateBox.setBounds(150, 170, 150, 25);
        frame.add(dateBox);

        // Number of Tickets Dropdown (1 to 5)
        JLabel ticketNumLabel = new JLabel("No. of Tickets:");
        ticketNumLabel.setBounds(40, 210, 120, 25);
        frame.add(ticketNumLabel);

        String ticketNumbers[] = {"1", "2", "3", "4", "5"};
        JComboBox<String> ticketNumBox = new JComboBox<>(ticketNumbers);
        ticketNumBox.setBounds(150, 210, 150, 25);
        frame.add(ticketNumBox);

        // Seats Label
        JLabel seatLabel = new JLabel("Select Seats:");
        seatLabel.setBounds(40, 250, 100, 25);
        frame.add(seatLabel);

        // Seats Checkboxes
        JCheckBox[] seats = new JCheckBox[10];
        String seatNames[] = {"A1","A2","A3","A4","A5","B1","B2","B3","B4","B5"};

        int x = 40, y = 280;
        for (int i = 0; i < seats.length; i++) {
            seats[i] = new JCheckBox(seatNames[i]);
            seats[i].setBounds(x, y, 60, 25);
            frame.add(seats[i]);
            x += 70;
            if (i == 4) {
                x = 40;
                y += 35;
            }
        }

        // Payment
        JLabel paymentLabel = new JLabel("Payment:");
        paymentLabel.setBounds(40, 360, 100, 25);
        frame.add(paymentLabel);

        String payments[] = {"UPI", "Debit Card", "Credit Card", "Cash"};
        JComboBox<String> paymentBox = new JComboBox<>(payments);
        paymentBox.setBounds(150, 360, 150, 25);
        frame.add(paymentBox);

        // Button
        JButton bookButton = new JButton("Pay & Book");
        bookButton.setBounds(220, 410, 130, 30);
        frame.add(bookButton);

        // Booking Action
        bookButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int selectedTicketCount = Integer.parseInt((String)ticketNumBox.getSelectedItem());

                ArrayList<String> selectedSeats = new ArrayList<>();
                for (JCheckBox seat : seats) {
                    if (seat.isSelected()) {
                        selectedSeats.add(seat.getText());
                    }
                }

                if (selectedSeats.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please select at least one seat");
                    return;
                }

                if (selectedSeats.size() != selectedTicketCount) {
                    JOptionPane.showMessageDialog(frame, "Number of tickets must match selected seats");
                    return;
                }

                int pricePerSeat = 200;
                int totalAmount = selectedSeats.size() * pricePerSeat;

                JOptionPane.showMessageDialog(frame,
                        "Booking Confirmed!\n\n" +
                        "Movie: " + movieBox.getSelectedItem() +
                        "\nDay: " + dayBox.getSelectedItem() +
                        "\nDate: " + dateBox.getSelectedItem() +
                        "\nTime: " + timeBox.getSelectedItem() +
                        "\nSeats: " + selectedSeats +
                        "\nTickets: " + selectedTicketCount +
                        "\nPayment: " + paymentBox.getSelectedItem() +
                        "\nTotal Amount: ₹" + totalAmount);
            }
        });

        frame.setVisible(true);
    }
}

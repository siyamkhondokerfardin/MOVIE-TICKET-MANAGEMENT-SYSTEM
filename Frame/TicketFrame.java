package Frame;
import Entity.*;
import java.lang.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.event.*;
import java.io.*;


public class TicketFrame extends JFrame implements MouseListener, ActionListener{
    private JPanel mainPanel;
    private Font titleFont, labelFont, totalFont;
    private Color bgDarkColor,titleColor,labelColor,csButtonColor,payableColor,calculateButtonColor,confirmButtonColor,tableBgColor;
    private JLabel titleLabel,logoLabel, customerNameLabel,mobileNumberLabel,referenceLabel,selectMovieLabel,
    cineplexBranchLabel,hallCategoryLabel,showTimeLabel, seatTypeLabel, comboAddOnsLabel,ticketQuantityLabel,
    specialNoteLabel, totalPayableLabel, bookedTableHeaderLabel;
    private JTextField customerNameField,mobileNumberField;
    private JTextArea specialNoteArea;
    private JScrollPane specialNoteScrollPane, bookedTicketsScrollPane;
    private JButton showHideCodeButton, calculateButton, confirmTicketButton, clearButton, exitButton;
    private ButtonGroup seatTypeGroup;
    private JPasswordField referenceCodeField;
    private JComboBox movieComboBox, branchComboBox, hallCategoryComboBox, showTimeComboBox, quantityComboBox;
    private JRadioButton standardSeatRadio, coupleSeatRadio;
    private JCheckBox popcornCheckBox, coldDrinksCheckBox, glasses3DCheckBox;
    private JTable bookedTicketsTable;
    private DefaultTableModel bookedTicketsTableModel;
    private ImageIcon cineplexLogo;
   
       public TicketFrame() {
        super("FF Cineplex - Movie Ticket Management System");
        super.setSize(1120, 720);
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        super.setLocationRelativeTo(null);


        bgDarkColor = new Color(20, 20, 28);
        titleColor = new Color(255, 255, 255);
        labelColor = new Color(192, 192, 192);
        csButtonColor = new Color(75, 85, 99);
        payableColor = new Color(255, 215, 0);
        calculateButtonColor = new Color(70, 130, 180);
        confirmButtonColor = new Color(46, 139, 87);
        tableBgColor = new Color(30, 30, 40);

        titleFont = new Font("Sans Serif", Font.BOLD, 24);
        labelFont = new Font("Sans Serif", Font.PLAIN, 13);
        totalFont = new Font("Sans Serif", Font.BOLD, 18);

        mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(bgDarkColor);
        
        titleLabel = new JLabel("FF Cineplex - Movie Ticket Management System");
        titleLabel.setBounds(30, 15, 650, 35);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(titleColor);
        
        mainPanel.add(titleLabel);

   		cineplexLogo = new ImageIcon("Picture/cineplex.png");
		logoLabel = new JLabel(cineplexLogo);
		logoLabel.setBounds(855, 10, 230, 55);
		mainPanel.add(logoLabel);

        customerNameLabel= new JLabel("Customer Name:");
        customerNameLabel.setBounds(30, 68, 145, 28);
        customerNameLabel.setFont(labelFont);
        customerNameLabel.setForeground(labelColor);
        mainPanel.add(customerNameLabel);

        customerNameField = new JTextField();
        customerNameField.setBounds(175, 68, 260, 28);
        customerNameField.setFont(labelFont);
        mainPanel.add(customerNameField);

        mobileNumberLabel= new JLabel("Mobile Number:");
        mobileNumberLabel.setBounds(30, 106, 145, 28);
        mobileNumberLabel.setFont(labelFont);
        mobileNumberLabel.setForeground(labelColor);
        mainPanel.add(mobileNumberLabel);

        mobileNumberField = new JTextField();
        mobileNumberField.setBounds(175, 106, 260, 28);
        mobileNumberField.setFont(labelFont);
        mainPanel.add(mobileNumberField);

        referenceLabel = new JLabel("Reference Number:");
        referenceLabel.setBounds(30, 144, 145, 28);
        referenceLabel.setFont(labelFont);
        referenceLabel.setForeground(labelColor);
        mainPanel.add(referenceLabel);

        referenceCodeField = new JPasswordField();
        referenceCodeField.setBounds(175, 144, 190, 28);
        referenceCodeField.setFont(labelFont);
        referenceCodeField.setEchoChar('*');
        mainPanel.add(referenceCodeField);

        showHideCodeButton = new JButton("Show");
        showHideCodeButton.setBounds(370, 144, 65, 28);
        showHideCodeButton.setFont(labelFont);
        showHideCodeButton.setBackground(csButtonColor);
        showHideCodeButton.setForeground(labelColor);
		showHideCodeButton.addActionListener(this);
        mainPanel.add(showHideCodeButton);

        selectMovieLabel = new JLabel("Select Movie:");
		selectMovieLabel.setBounds(30, 182, 145, 28);
		selectMovieLabel.setFont(labelFont);
		selectMovieLabel.setForeground(labelColor);
		mainPanel.add(selectMovieLabel);

        String[] movies = new String[]
		{
			"Dune: Part Two (2D/3D)",
			"Deadpool & Wolverine",
			"One Piece: Red",
			"Interstellar (Re-Release)",
			"Avatar: Fire and Ash"
		};
        movieComboBox = new JComboBox(movies);
		movieComboBox.setBounds(175, 182, 260, 28);
		movieComboBox.setFont(labelFont);
		mainPanel.add(movieComboBox);
        cineplexBranchLabel = new JLabel("Cineplex Branch:");
		cineplexBranchLabel.setBounds(30, 220, 145, 28);
		cineplexBranchLabel.setFont(labelFont);
		cineplexBranchLabel.setForeground(labelColor);
		mainPanel.add(cineplexBranchLabel);

		String[] branches = new String[]
		{
			"Bashundhara City Mall",
			"Shimanto Shambhar (Dhanmondi)",
			"SKS Tower (Mohakhali)",
			"Sony Square (Mirpur)",
			"Military Museum (Bijoy Sarani)"
		};
		branchComboBox = new JComboBox(branches);
		branchComboBox.setBounds(175, 220, 260, 28);
		branchComboBox.setFont(labelFont);
		mainPanel.add(branchComboBox);

		hallCategoryLabel = new JLabel("Hall Category:");
		hallCategoryLabel.setBounds(30, 258, 145, 28);
		hallCategoryLabel.setFont(labelFont);
		hallCategoryLabel.setForeground(labelColor);
		mainPanel.add(hallCategoryLabel);

		String[] halls = new String[]
		{
			"Regular 2D (400 BDT)",
			"3D / Atmos (600 BDT)",
			"VIP / Premium (700 BDT)",
			"Hall of Fame (1000 BDT)"
		};
		hallCategoryComboBox = new JComboBox(halls);
		hallCategoryComboBox.setBounds(175, 258, 260, 28);
		hallCategoryComboBox.setFont(labelFont);
		
		mainPanel.add(hallCategoryComboBox);

        showTimeLabel = new JLabel("Show Time:");
		showTimeLabel.setBounds(30, 296, 145, 28);
		showTimeLabel.setFont(labelFont);
		showTimeLabel.setForeground(labelColor);
		mainPanel.add(showTimeLabel);

		String[] times = new String[] {"11:00 AM", "02:15 PM", "05:30 PM", "08:45 PM"};
		showTimeComboBox = new JComboBox(times);
		showTimeComboBox.setBounds(175, 296, 260, 28);
		showTimeComboBox.setFont(labelFont);
		mainPanel.add(showTimeComboBox);

        seatTypeLabel = new JLabel("Seat Type:");
		seatTypeLabel.setBounds(30, 334, 145, 28);
		seatTypeLabel.setFont(labelFont);
		seatTypeLabel.setForeground(labelColor);
		mainPanel.add(seatTypeLabel);

        standardSeatRadio = new JRadioButton("Standard", true);
		standardSeatRadio.setBounds(175, 334, 90, 28);
		standardSeatRadio.setBackground(bgDarkColor);
		standardSeatRadio.setForeground(labelColor);

		mainPanel.add(standardSeatRadio);

        coupleSeatRadio = new JRadioButton("Couple / Recliner (+200)");
		coupleSeatRadio.setBounds(265, 334, 185, 28);
		coupleSeatRadio.setBackground(bgDarkColor);
		coupleSeatRadio.setForeground(labelColor);
		
		mainPanel.add(coupleSeatRadio);

        seatTypeGroup = new ButtonGroup();
        seatTypeGroup.add(standardSeatRadio);
		seatTypeGroup.add(coupleSeatRadio);

        comboAddOnsLabel = new JLabel("Combo Add-ons:");
		comboAddOnsLabel.setBounds(30, 372, 145, 28);
		comboAddOnsLabel.setFont(labelFont);
		comboAddOnsLabel.setForeground(labelColor);
		mainPanel.add(comboAddOnsLabel);

		popcornCheckBox = new JCheckBox("Popcorn (+250)");
		popcornCheckBox.setBounds(175, 372, 125, 28);
		popcornCheckBox.setBackground(bgDarkColor);
		popcornCheckBox.setForeground(labelColor);
		
		mainPanel.add(popcornCheckBox);

		coldDrinksCheckBox = new JCheckBox("Cold Drinks (+150)");
		coldDrinksCheckBox.setBounds(300, 372, 145, 28);
		coldDrinksCheckBox.setBackground(bgDarkColor);
		coldDrinksCheckBox.setForeground(labelColor);
		
		mainPanel.add(coldDrinksCheckBox);

		glasses3DCheckBox = new JCheckBox("3D Glasses (+100)");
		glasses3DCheckBox.setBounds(175, 400, 150, 26);
		glasses3DCheckBox.setBackground(bgDarkColor);
		glasses3DCheckBox.setForeground(labelColor);
		
		mainPanel.add(glasses3DCheckBox);

        ticketQuantityLabel = new JLabel("Ticket Quantity:");
		ticketQuantityLabel.setBounds(30, 434, 145, 28);
		ticketQuantityLabel.setFont(labelFont);
		ticketQuantityLabel.setForeground(labelColor);
		mainPanel.add(ticketQuantityLabel);

        String[] quantities = new String[] {"1", "2", "3", "4", "5", "6"};
		quantityComboBox = new JComboBox(quantities);
		quantityComboBox.setBounds(175, 434, 100, 28);
		quantityComboBox.setFont(labelFont);
		
		mainPanel.add(quantityComboBox);

        specialNoteLabel = new JLabel("Special Note:");
		specialNoteLabel.setBounds(30, 472, 145, 28);
		specialNoteLabel.setFont(labelFont);
		specialNoteLabel.setForeground(labelColor);
		mainPanel.add(specialNoteLabel);

        specialNoteArea = new JTextArea();
		specialNoteArea.setFont(new Font("SansSerif", Font.PLAIN, 12));
		specialNoteScrollPane = new JScrollPane(specialNoteArea);
		specialNoteScrollPane.setBounds(175, 472, 260, 58);
		mainPanel.add(specialNoteScrollPane);

        totalPayableLabel = new JLabel("Total Payable: 400.0 BDT");
		totalPayableLabel.setBounds(30, 542, 380, 32);
		totalPayableLabel.setFont(totalFont);
		totalPayableLabel.setForeground(payableColor);
		mainPanel.add(totalPayableLabel);

        calculateButton = new JButton("Calculate");
		calculateButton.setBounds(30, 590, 100, 38);
		calculateButton.setFont(labelFont);
		calculateButton.setBackground(calculateButtonColor);
		calculateButton.setForeground(labelColor);
		calculateButton.addActionListener(this);	
		mainPanel.add(calculateButton);

        confirmTicketButton = new JButton("Confirm Ticket");
		confirmTicketButton.setBounds(140, 590, 135, 38);
		confirmTicketButton.setFont(labelFont);
		confirmTicketButton.setBackground(confirmButtonColor);
		confirmTicketButton.setForeground(labelColor);
		confirmTicketButton.addActionListener(this);
		mainPanel.add(confirmTicketButton);

        clearButton = new JButton("Clear");
		clearButton.setBounds(285, 590, 80, 38);
		clearButton.setFont(labelFont);
		clearButton.setBackground(csButtonColor);
		clearButton.setForeground(labelColor);
		
        clearButton.addActionListener(this);
		mainPanel.add(clearButton);

		exitButton = new JButton("Exit");
		exitButton.setBounds(375, 590, 75, 38);
		exitButton.setFont(labelFont);
		exitButton.setBackground(Color.RED);
		exitButton.setForeground(labelColor);
		exitButton.addActionListener(this);
        
		mainPanel.add(exitButton);

        bookedTableHeaderLabel = new JLabel("BOOKED TICKETS & RECEIPT LOG");
		bookedTableHeaderLabel.setBounds(470, 68, 350, 25);
		bookedTableHeaderLabel.setFont(labelFont);
		bookedTableHeaderLabel.setForeground(labelColor);
		mainPanel.add(bookedTableHeaderLabel);

		String[] columnNames = new String[]
       {
	    "Customer",
	    "Phone",
	    "Refer Code",
	    "Movie",
	    "Branch",
	    "Hall",
	    "Time",
	    "Seat",
	    "Add-ons",
	    "Quantity",
	    "Total Paid",
	    "Special Note"
      };

		bookedTicketsTableModel = new DefaultTableModel(columnNames, 0);

		bookedTicketsTable = new JTable(bookedTicketsTableModel);
		bookedTicketsTable.setDefaultEditor(Object.class, null);
		bookedTicketsTable.setFont(new Font("SansSerif", Font.PLAIN, 12));
		bookedTicketsTable.setRowHeight(26);
		bookedTicketsTable.setBackground(tableBgColor);
		bookedTicketsTable.setForeground(labelColor);
		bookedTicketsTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

		JTableHeader tableHeader = bookedTicketsTable.getTableHeader();
		tableHeader.setFont(new Font("SansSerif", Font.BOLD, 12));
		tableHeader.setBackground(tableBgColor);
		tableHeader.setForeground(labelColor);
		tableHeader.setReorderingAllowed(false);
		tableHeader.setResizingAllowed(false);

		int[] columnWidths = new int[] {110, 100, 95, 150, 165, 110, 75, 70, 230, 65, 90, 160};
		for(int i = 0; i < columnWidths.length; i++)
		{
			bookedTicketsTable.getColumnModel().getColumn(i).setPreferredWidth(columnWidths[i]);
		}


		bookedTicketsScrollPane = new JScrollPane(bookedTicketsTable);
		bookedTicketsScrollPane.setBounds(470, 100, 615, 528);
		bookedTicketsScrollPane.getViewport().setBackground(tableBgColor);
		bookedTicketsTable.addMouseListener(this);
		mainPanel.add(bookedTicketsScrollPane);

        super.add(mainPanel);
    }
	public void mouseClicked(MouseEvent me) {
    if(me.getSource() == bookedTicketsTable) {
        int row = bookedTicketsTable.getSelectedRow();
        if(row != -1) {
            String fullNote = bookedTicketsTableModel.getValueAt(row, 11).toString();
            JOptionPane.showMessageDialog(this, fullNote, "Special Note", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
      public void mousePressed(MouseEvent me) {}
      public void mouseReleased(MouseEvent me) {}
      public void mouseEntered(MouseEvent me) {}
      public void mouseExited(MouseEvent me) {}

	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource() == exitButton)
		{
			System.exit(0);
		}
		else if(ae.getSource() == showHideCodeButton)
		{
			if(referenceCodeField.getEchoChar() == '*')
			{
				referenceCodeField.setEchoChar((char) 0);
				showHideCodeButton.setText("Hide");
			}
			else
			{
				referenceCodeField.setEchoChar('*');
				showHideCodeButton.setText("Show");
			}
		}
		else if(ae.getSource() == hallCategoryComboBox || ae.getSource() == quantityComboBox ||
				ae.getSource() == standardSeatRadio || ae.getSource() == coupleSeatRadio ||
				ae.getSource() == popcornCheckBox || ae.getSource() == coldDrinksCheckBox ||
				ae.getSource() == glasses3DCheckBox || ae.getSource() == calculateButton)
		{
			String hall = getSelectedHall();
			String seat = getSelectedSeat();
			String addOns = getSelectedAddOns();
			int qty = Integer.parseInt(quantityComboBox.getSelectedItem().toString());

			Ticket tempTicket = new Ticket("", "", "", "", "", hall, "", seat, addOns, "", qty);
			totalPayableLabel.setText("Total Payable: " + tempTicket.getTotalAmount() + " BDT");
		}
		else if(ae.getSource() == confirmTicketButton)
		{
			String name = customerNameField.getText();
			String phone = mobileNumberField.getText();
			String code = new String(referenceCodeField.getPassword());

			if(name.equals("") || phone.equals("") )
			{
				JOptionPane.showMessageDialog(this, "Please fill up all information!");
				
			}
			else
			{
				if(code.equals("")) { code = "None"; }
				String movie = movieComboBox.getSelectedItem().toString();
				String branch = branchComboBox.getSelectedItem().toString();
				String hall = getSelectedHall();
				String time = showTimeComboBox.getSelectedItem().toString();
				String seat = getSelectedSeat();
				String addOns = getSelectedAddOns();
				String note = specialNoteArea.getText();
				int qty = Integer.parseInt(quantityComboBox.getSelectedItem().toString());

				Ticket ticket = new Ticket(name, phone, code, movie, branch, hall, time, seat, addOns, note, qty);
				ticket.insertInfo();

				JOptionPane.showMessageDialog(this, "Information saved!\nMovie: " + movie + "\nTotal Paid: " + ticket.getTotalAmount() + " BDT");
				check();
			}
		}
		else if(ae.getSource() == clearButton)
		{
			customerNameField.setText("");
			mobileNumberField.setText("");
			referenceCodeField.setText("");
			referenceCodeField.setEchoChar('*');
			showHideCodeButton.setText("Show");
			movieComboBox.setSelectedIndex(0);
			branchComboBox.setSelectedIndex(0);
			hallCategoryComboBox.setSelectedIndex(0);
			showTimeComboBox.setSelectedIndex(0);
			standardSeatRadio.setSelected(true);
			popcornCheckBox.setSelected(false);
			coldDrinksCheckBox.setSelected(false);
			glasses3DCheckBox.setSelected(false);
			quantityComboBox.setSelectedIndex(0);
			specialNoteArea.setText("");
			totalPayableLabel.setText("Total Payable: 400.0 BDT");
		}
	}

	private void check()
	{
		Ticket.loadAllTicketsToTable(bookedTicketsTableModel);
	}

	private String getSelectedHall()
	{
		String item = hallCategoryComboBox.getSelectedItem().toString();
		if(item.equals("VIP / Premium (700 BDT)"))
		{
			return "VIP / Premium";
		}
		else if(item.equals("3D / Atmos (600 BDT)"))
		{
			return "3D / Atmos";
		}
		else if(item.equals("Hall of Fame (1000 BDT)"))
		{
			return "Hall of Fame";
		}
		else
		{
			return "Regular 2D";
		}
	}

	private String getSelectedSeat()
	{
		if(coupleSeatRadio.isSelected())
		{
			return "Couple / Recliner (+200 BDT)";
		}
		else
		{
			return "Standard";
		}
	}

	private String getSelectedAddOns()
	{
		String addOns = "";
		if(popcornCheckBox.isSelected())
		{
			addOns = addOns + "Popcorn";
		}
		if(coldDrinksCheckBox.isSelected())
		{
			if(!addOns.equals(""))
			{
				addOns = addOns + " + ";
			}
			addOns = addOns + "Cold Drinks";
		}
		if(glasses3DCheckBox.isSelected())
		{
			if(!addOns.equals(""))
			{
				addOns = addOns + " + ";
			}
			addOns = addOns + "3D Glasses";
		}
		if(addOns.equals(""))
		{
			addOns = "None";
		}
		return addOns;
	}
}
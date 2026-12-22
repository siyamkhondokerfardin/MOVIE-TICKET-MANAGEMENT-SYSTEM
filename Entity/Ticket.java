package Entity;
import java.lang.*;
import javax.swing.*;
import javax.swing.table.*;
import java.io.*;

public class Ticket
{
	private String customerName;
	private String mobileNumber;
	private String referenceCode;
	private String movieName;
	private String branchName;
	private String hallCategory;
	private String showTime;
	private String seatType;
	private String addOns;
	private String specialNote;
	private int quantity;
	private double totalAmount;

	private File ticketFile;
	private FileWriter fileWriter;

	public Ticket() { }

	public Ticket(String customerName, String mobileNumber, String referenceCode, String movieName,
				  String branchName, String hallCategory, String showTime, String seatType,
				  String addOns, String specialNote, int quantity)
	{
		this.customerName = customerName;
		this.mobileNumber = mobileNumber;
		this.referenceCode = referenceCode;
		this.movieName = movieName;
		this.branchName = branchName;
		this.hallCategory = hallCategory;
		this.showTime = showTime;
		this.seatType = seatType;
		this.addOns = addOns;
		this.specialNote = specialNote;
		this.quantity = quantity;
		this.totalAmount = calculateTotal();
	}

	public double calculateTotal()
	{
		double unitPrice = 400.0;

		if(hallCategory.equals("VIP / Premium"))
		{
			unitPrice = 700.0;
		}
		else if(hallCategory.equals("3D / Atmos"))
		{
			unitPrice = 600.0;
		}
		else if(hallCategory.equals("Hall of Fame"))
		{
			unitPrice = 1000.0;
		}

		if(seatType.equals("Couple / Recliner (+200 BDT)"))
		{
			unitPrice = unitPrice + 200.0;
		}

		double addOnCost = 0.0;
		if(addOns.indexOf("Popcorn") != -1)
		{
			addOnCost = addOnCost + 250.0;
		}
		if(addOns.indexOf("Cold Drinks") != -1)
		{
			addOnCost = addOnCost + 150.0;
		}
		if(addOns.indexOf("3D Glasses") != -1)
		{
			addOnCost = addOnCost + 100.0;
		}

		return (unitPrice * quantity) + addOnCost;
	}

	public double getTotalAmount()
	{
		return totalAmount;
	}

	public void insertInfo()
	{
		try
		{
			ticketFile = new File("./Data/tickets.txt");
			if(!ticketFile.exists())
			{
				ticketFile.createNewFile();
			}

			String shortSeat = "Standard";
			if(seatType.equals("Couple / Recliner (+200 BDT)"))
			{
				shortSeat = "Couple";
			}

			String cleanNote = specialNote.replace("\n", " ").replace("\r", " ").replace(",", " ").trim();
              if(cleanNote.equals(""))
              {
	            cleanNote = "None";
            }

			fileWriter = new FileWriter(ticketFile, true);
			fileWriter.write(customerName + "," + mobileNumber + "," + referenceCode + "," + movieName + "," +
							 branchName + "," + hallCategory + "," + showTime + "," + shortSeat + "," +
							 addOns + "," + quantity + "," + totalAmount + " BDT," + cleanNote + "\n");
			fileWriter.flush();
			fileWriter.close();
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
			JOptionPane.showMessageDialog(null, "Error writing to file!");
		}
	}

	public static void loadAllTicketsToTable(DefaultTableModel tableModel)
	{
		tableModel.setRowCount(0);
		try
		{
			File ticketFile = new File("./Data/tickets.txt");
			if(ticketFile.exists())
			{
				FileReader fileReader = new FileReader(ticketFile);
				BufferedReader bufferedReader = new BufferedReader(fileReader);
				String line;
				while((line = bufferedReader.readLine()) != null)
				{
					if(!line.equals(""))
					{
						String[] parts = line.split(",");
						if(parts.length >= 12)
                       {
	                     Object[] rowData = new Object[]
	                       {
		                     parts[0],
		                     parts[1],
		                     parts[2],
		                     parts[3],
		                     parts[4],
		                     parts[5],
		                     parts[6],
		                     parts[7],
		                     parts[8],
		                     parts[9],
		                     parts[10],
		                     parts[11]
	                        };
	                      tableModel.addRow(rowData);
                        }
					}
				}
				bufferedReader.close();
			}
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
			JOptionPane.showMessageDialog(null, "Error reading file!");
		}
	}
}
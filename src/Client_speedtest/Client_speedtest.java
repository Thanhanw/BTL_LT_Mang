package Client_speedtest;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class Client_speedtest {
	public static void main(String[] args) {
		try {
			DatagramSocket client = new DatagramSocket();
			
			InetAddress serveraddress = InetAddress.getLocalHost();
			
			int port = 2000;
			
			String message = "hello server, im bean";
			byte[] sendData = message.getBytes();
			
			DatagramPacket sendpacket = new DatagramPacket(sendData, sendData.length, serveraddress, port);
			
			client.send(sendpacket);
			
			byte[] receiveData = new byte[1024];
			while(true) {
				DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length); 
				client.receive(receivePacket);
				String data = new String(receivePacket.getData(), 0, receivePacket.getLength());
				Double speed = Double.parseDouble(data);
				System.out.println(speed + " mbps");
			}
			
		} catch (SocketException e) {
			e.printStackTrace();
		}catch (IOException e2) {
			e2.printStackTrace();}
		
	}
}

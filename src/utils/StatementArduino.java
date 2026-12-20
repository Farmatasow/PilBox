package utils;

import com.fazecast.jSerialComm.SerialPort;
import java.io.OutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class StatementArduino {

    private SerialPort arduinoPort;
    private OutputStream output;
    private BufferedReader input;

    // Establish the connection
    public boolean connect(String portName) {

        arduinoPort = SerialPort.getCommPort(portName);

        arduinoPort.setComPortParameters(
            9600,
            8,
            SerialPort.ONE_STOP_BIT,
            SerialPort.NO_PARITY
        );

        arduinoPort.setComPortTimeouts(
            SerialPort.TIMEOUT_READ_SEMI_BLOCKING,
            3000,
            0
        );

        if (arduinoPort.openPort()) {

            try {
                Thread.sleep(2000);

                output = arduinoPort.getOutputStream();
                input = new BufferedReader(
                    new InputStreamReader(arduinoPort.getInputStream())
                );

                return true;

            } catch (Exception e) {
                System.out.println("CONNECTION_ERROR");
                return false;
            }
        }

        return false;
    }

    // Send a command to Arduino
    public String sendCommand(String command) {

        try {
            output.write((command + "\n").getBytes());
            output.flush();

            return input.readLine();

        } catch (Exception e) {
            return "COMMUNICATION_ERROR";
        }
    }

    // Open a compartment
    public void openCompartment(int compartmentNumber) {
        sendCommand("OPEN:" + compartmentNumber);
    }

    // Close a compartment
    public void closeCompartment(int compartmentNumber) {
        sendCommand("CLOSE:" + compartmentNumber);
    }

    // Close the serial connection
    public void disconnect() {

        if (arduinoPort != null && arduinoPort.isOpen()) {
            arduinoPort.closePort();
        }
    }
}
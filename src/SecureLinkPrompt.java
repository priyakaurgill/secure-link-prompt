/*
In this program, it asks the user to enter a Url using a GUI popup.
Next, it checks the protocol and shows whether the link is
secure, insecure, or unknown.
 */

import javax.swing.JOptionPane;

public class SecureLinkPrompt {

    // This is the main method, starting point of the program
    public static void main(String[] args) {

        // String variable to store the URL entered by user
        String url;

        // Prompt the user to enter a URL using GUI input dialog
        url = JOptionPane.showInputDialog(null, "Enter a URL:");

        // Check if the URL starts with http://
        if (url.startsWith("http://")) {
            JOptionPane.showMessageDialog(
                    null,
                    "Insecure (no encryption)"
            );
        }

        // Check if the URL starts with https://
        else if (url.startsWith("https://")) {
            JOptionPane.showMessageDialog(
                    null,
                    "Secure (encrypted)"
            );
        }

        // Any other input or protocol
        else {
            JOptionPane.showMessageDialog(
                    null,
                    "Unrecognized or other protocol"
            );
        }
    }
}

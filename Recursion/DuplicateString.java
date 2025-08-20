public class DuplicateString {
    public static void main(String[] args) {
        String name = "appnnacollege";
        StringBuilder ch = new StringBuilder("");
        ch.append(name.charAt(0)); // Append the first character

        for (int i = 1; i < name.length(); i++) {
            char currentChar = name.charAt(i);
            boolean foundDuplicate = false;
            
            // Check if the current character already exists in the StringBuilder
            for (int j = 0; j < ch.length(); j++) {
                if (ch.charAt(j) == currentChar) {
                    foundDuplicate = true;
                    break;
                }
            }

            // If the character is not a duplicate, append it to the StringBuilder
            if (!foundDuplicate) {
                ch.append(currentChar);
            }
        }

        String result = ch.toString();
        System.out.println(result); // Print the result
    }
}

class CharacterCheck {
    public static void main(String[] args) {
        char ch = 'G';

        if (Character.isLowerCase(ch))
            System.out.println("Lowercase");
        else if (Character.isUpperCase(ch))
            System.out.println("Uppercase");
        else if (Character.isDigit(ch))
            System.out.println("Digit");
        else
            System.out.println("Special Character");
    }
}
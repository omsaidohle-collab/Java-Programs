class ValueConversion {
    public static void main(String[] args) {

        Number n = Double.valueOf(123.75);

        System.out.println("Byte Value = " + n.byteValue());

        System.out.println("Int Value = " + n.intValue());

        System.out.println("Float Value = " + n.floatValue());

        System.out.println("Double Value = " + n.doubleValue());
    }
}
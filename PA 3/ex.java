class ex {
    public static void main(String args[] ) {
        MyLinkedList<Integer> ref = new MyLinkedList<>();

        ref.add(1);
        ref.add(1);

        System.out.print(ref.getNth(0).getElement());
    }
}
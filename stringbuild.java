class Main{
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("Nali");
        sb.append("naksha");
        System.out.println(sb);
        System.out.println(sb.reverse());
        System.out.println(sb.delete(5,7));
        System.out.println(sb.insert(6,","));
        System.out.println(sb.length());
    }
}

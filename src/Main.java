void main() {

    Student bill = new Student(1, "Bill");
    Student susie = new Student(2, "Susie");

    Student potts = bill;

    System.out.println(bill.equals(potts));
}

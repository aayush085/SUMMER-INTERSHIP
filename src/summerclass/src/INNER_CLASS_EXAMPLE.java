class OuterClassWithStatic {
    static  private int staticVar = 20;
    static class StaticNestedClass {
        void show() {
            System.out.println("Inside Static Nested Class");
            System.out.println("staticVar = " + staticVar);
        }
    }
}
 class INNER_CLASS_EXAMPLE{
     public static void main(String[] args) {
         System.out.println("Stactic Inner class concept ");
         OuterClassWithStatic.StaticNestedClass nested = new OuterClassWithStatic.StaticNestedClass();
         nested.show();
     }
 }
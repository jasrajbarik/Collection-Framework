package com.kodewala.TreeSet.Collection2;

public class Product implements Comparable<Product> {

    String item;
    String type;

    public Product(String _item, String _type) {
        super();
        this.item=_item;
        this.type=_type;
    }

    @Override
    public int compareTo(Product p) {

     /*   System.out.println("Comparing : "+this.item+ ", against(existing) : " + p.item);
        System.out.println("The result is "+ this.item.compareTo(p.item)+"\n");*/

        int result = this.item.compareTo(p.item);
        if(result ==0 ) {
            return this.type.compareTo(p.type);
        }
        return this.item.compareTo(p.item);
    }
}

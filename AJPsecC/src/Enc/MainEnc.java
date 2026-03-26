package Enc;
import java.util.*;
class Product{
	int Pid;
	int Price;
	int Quantity;
	String PName;
	Product(int Pid, String PName,int Price,int Quantity){
		this.Pid=Pid;
		this.PName=PName;
		this.Price=Price;
		this.Quantity=Quantity;
	}
	void getPid()
	{
		
	}
	void getProductName()
	{
		
	}
	void getPrice()
	{
		
	}
	void getQuantity()
	{
		
	}
}

class MainEnc {
  public static void main(String []args)
  {
	  ArrayList<Product> list=new ArrayList<Product>();
	  for(int i=0;i<6;i++)
	  {
		  list.add(new Product(i,"Mobile",20000,10));
	  }
	  System.out.println("Product ID\tProduct Name\tPrice\tQuantity");
//	  Product p1 =new Product(1,"Mobile",20000,10);
////	  String result =String.format("pid=%d, PName=%s, Price=%f, and Quality=%d");
//	  p1.getPid().p1.getProductName().p1.getPrice().p1.getQuantity();
//	  System.err.println(result);
	  for(Product p:list)
	  {
		  String result =String.format("pid=%d, PName=%s, Price=%f, and Quality=%d");
		  p.getPid().p.getProductName().p.getPrice().p.getQuantity();
		  System.err.println(result);
	  }
  }
}

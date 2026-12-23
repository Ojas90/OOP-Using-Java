
public class CatMain {

	public static void main(String[] args) {
		Cat myCat = new Cat();
		Cat yourCat = new Cat(2,"Ana","American Shorthair","Brown",1.3f);
		Cat ourCat = new Cat("Merry","British Shorthair","Golden",4.1f,3);
		System.out.println(myCat.getCatId());
		System.out.println(yourCat.getCatId());
		System.out.println(ourCat.getCatId());
		/*myCat.setCatId(1);
		myCat.setName("Jinny");
		myCat.setBreed("Persian");
		myCat.setColor("White");
		myCat.setAge(4.3f);*/
		
		myCat.walk();
		System.out.println("====================");
		yourCat.walk();
		System.out.println("====================");
		ourCat.walk();
		
		
	}

}
















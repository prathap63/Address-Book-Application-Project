package addressBook;


	import controller.AddressBookController;
	import view.AddressBookView;

	public class Main {
	    public static void main(String[] args) {
	        AddressBookView view = new AddressBookView();
	        AddressBookController controller = new AddressBookController(view);
	        controller.run();
	    }
	}




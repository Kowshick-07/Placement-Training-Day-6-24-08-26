package collection_frame;

import java.util.ListIterator;
import java.util.Stack;

class Browser{
	Stack<String> history=new Stack<>();

void visit(String url) {
	history.push(url);
}

void back() {
	if(!history.isEmpty()) {
		history.pop();
	}else {
		System.out.println("Stack is empty");
	}
}

String getCurrentPage() {
	  return history.peek();
}
void showAllHistroy() {
	if(!history.isEmpty()) {
//		for(String num:history) {
//			System.out.println(num);
//		}
		ListIterator<String> his=history.listIterator(history.size());
		while(his.hasPrevious()) {
			String history=his.previous();
			System.out.println(history);
		}
	}else {
		System.out.println("Stack is empty");
	}
}	
}

public class BrowserApplication {

	public static void main(String[] args) {
		Browser a=new Browser();
		a.visit("https.....");
		a.visit("google");
		a.visit("insta");
		a.visit("Facebook");
		a.visit("Twitter");
		a.back();
		a.getCurrentPage();
		System.out.println("Current page:"+a.getCurrentPage());
		a.showAllHistroy();
		
	}

}

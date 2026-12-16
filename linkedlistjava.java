package pp;
class node{
	int data;
	node next;
	node(int data)
	{
		this.data=data;
		this.next=null;
	}
}
public class linkedlist {
	private node head;
	void insertatbeg(int data)
	{
		node nn = new node(data);
		nn.next=head;
		head=nn;
	}
	void insertatend(int data)
	{
		node nn = new node(data);
		if(head==null)
		{
			nn.next=head;
			head=nn;
			return;
		}
		node temp=head;
		while(temp.next!=null) {
			temp=temp.next;
		}
		nn.next=temp.next;
		temp.next=nn;	
	}
	void insertatpos(int pos,int data)
	{
		if(pos<0) {
			System.out.println("invalid pos");
			return;
		}
		node temp=head;
		node nn = new node(data);
		for(int i=0;i<pos-1;i++)
		{
			temp=temp.next;
		}
		nn.next=temp.next;
		temp.next=nn;
	}
	void deleteelement(int data)
	{
		node temp=head;
		if(head.data==data)
		{
			head=head.next;
			return;
		}
		while(temp.next!=null&&temp.next.data!=data)
		{
			temp=temp.next;
		}
		if(temp.next==null)
		{
			System.out.println("not found element to delete");
			return;
		}
		temp.next=temp.next.next;	
	}
	void deleteepos(int pos)
	{
		node temp=head;
		if(pos<0) {
			System.out.println("invalid pos");
			return;
		}
		if(pos==0)
		{
			head=head.next;
			return;
		}
		for(int i=0;i<pos-1;i++)
		{
			temp=temp.next;
		}
		if(temp.next==null)
		{
			System.out.println("not found element to delete");
			return;
		}
		temp.next=temp.next.next;	
	}
	void search(int data)
	{
		node temp=head;
		while(temp!=null)
		{
			if(temp.data==data)
			{
				System.out.println("found element");
				return;
			}
			temp=temp.next;
		}
		System.out.println("notfound");
	}
	void display() {
		node temp=head;
		while(temp!=null)
		{
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		System.out.println();
	}
	public static void main(String[] args) {
		linkedlist l = new linkedlist();
		l.insertatbeg(16);
		l.insertatbeg(98);
		l.insertatbeg(86);
		l.insertatbeg(23);
		l.insertatbeg(1);
		l.display();
		l.insertatend(5);
		l.insertatend(37);
		l.display();
		l.insertatpos(4, 75);
		l.display();
		l.deleteelement(23);
		l.display();
		l.deleteepos(3);
		l.display();
		l.search(37);
		l.display();
	}

}

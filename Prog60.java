//52.How to create Interface in java Program
interface Message {
	void sendMessage();
}
class MessageImp1 implements Message{
	public void sendMessage() {
		System.out.println("Sending Message through Imp1");
	}
}
public class Prog60{

	public static void main(String[] args) {
    Message msg = new MessageImp1();
    msg.sendMessage();
	}

}


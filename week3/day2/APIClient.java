package week3.day2;

public class APIClient {
	
	public void sendRequest(String endpoint)
	{
		System.out.println("Endpoint :"+endpoint);
	}
	public void sendRequest(String endpoint,String requestBody,Boolean requestStatus)
	{
		System.out.println("Endpoint :"+endpoint+"|| "+"Request body :"+requestBody+"|| "+"Request Status :"+requestStatus);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		APIClient apiCall=new APIClient();
		apiCall.sendRequest("Google");
		apiCall.sendRequest("Edge", "Connection Request", true);

	}

}

package abhi.homework2;

public class Transport {
	
	public TransportBy transportBy;
	
	public Transport(TransportBy transportBy) {
		this.transportBy = transportBy;
	}
	
	public Transport() {
		
	}
	
	public void setTransportBy(TransportBy transportBy) {
		this.transportBy = transportBy;
	}
	
	public void journey() {
		System.out.println(this.transportBy.travel());
	}

}

package main.com.hotel.domain;

import main.com.hotel.reserverdetail.Address;
import main.com.hotel.reserverdetail.Name;

public class Guest {

    private final Name name;

    public Guest(Name name, Address address) {
        if (name == null) {
            throw new IllegalArgumentException("Guest name cannot be null");
        }
        this.name = name;
    }
    



	public Guest(String string) {
		this.name = null;
		// TODO Auto-generated constructor stub
	}



	public Name getName() {
        return name;
    }

	@Override
	public String toString() {
		return "Guest [name=" + name + ", getName()=" + getName() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

	public Object getAddress() {
		// TODO Auto-generated method stub
		return null;
	}

	
}

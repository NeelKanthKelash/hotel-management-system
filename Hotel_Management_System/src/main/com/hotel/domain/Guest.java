package main.com.hotel.domain;

import main.com.hotel.reserverdetail.Name;

public class Guest {

    private final Name name;

    public Guest(Name name) {
        if (name == null) {
            throw new IllegalArgumentException("Guest name cannot be null");
        }
        this.name = name;
    }

    public Name getName() {
        return name;
    }

	public Object getAddress() {
		// TODO Auto-generated method stub
		return null;
	}
}

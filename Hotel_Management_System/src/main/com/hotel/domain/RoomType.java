package main.com.hotel.domain;


import java.util.Objects;

import main.com.hotel.reserverdetail.Money;
import main.com.hotel.reserverdetail.RoomKind;

public class RoomType {

    private final RoomKind kind;
    private final Money cost;

    public RoomType(RoomKind kind, Money cost) {
        if (kind == null || cost == null) {
            throw new IllegalArgumentException("RoomType fields cannot be null");
        }
        this.kind = kind;
        this.cost = cost;
    }

    public RoomKind getKind() {
        return kind;
    }

    public Money getCost() {
        return cost;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RoomType)) return false;
        RoomType roomType = (RoomType) o;
        return kind == roomType.kind && cost.equals(roomType.cost);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, cost);
    }

	@Override
	public String toString() {
		return "RoomType [kind=" + kind + ", cost=" + cost + ", getKind()=" + getKind() + ", getCost()=" + getCost()
				+ ", hashCode()=" + hashCode() + ", getClass()=" + getClass() + ", toString()=" + super.toString()
				+ "]";
	}
    
    
    
}

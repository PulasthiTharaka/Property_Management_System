package com.pms.property;

import java.math.BigDecimal;

/** A property listed for sale. */
public class Property {

	private final int id;
	private final String type;
	private final String size;
	private final String city;
	private final String near;
	private final BigDecimal price;

	public Property(int id, String type, String size, String city, String near, BigDecimal price) {
		this.id = id;
		this.type = type;
		this.size = size;
		this.city = city;
		this.near = near;
		this.price = price;
	}

	public int getId() {
		return id;
	}

	public String getType() {
		return type;
	}

	public String getSize() {
		return size;
	}

	public String getCity() {
		return city;
	}

	public String getNear() {
		return near;
	}

	public BigDecimal getPrice() {
		return price;
	}
}

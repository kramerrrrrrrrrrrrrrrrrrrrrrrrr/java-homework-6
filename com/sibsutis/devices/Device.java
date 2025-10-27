package com.sibsutis.devices;

import com.sibsutis.Printable;
import java.util.Objects;

public abstract class Device implements Printable {
    protected int device;
    protected int price;
    protected String ip;

    public Device(int device, int price, String ip) {
        this.device = device;
        this.price = price;
        this.ip = ip;
    }

    public int split() {
        return this.device;
    }

    public abstract String getDeviceType();

    @Override
    public String sprint() {
        return "Device{id=" + device + ", price=" + price + ", ip=" + ip + ", type=" + getDeviceType() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Device device1 = (Device) o;
        return device == device1.device && price == device1.price && Objects.equals(ip, device1.ip);
    }

    @Override
    public int hashCode() {
        return Objects.hash(device, price, ip);
    }
}

package oops.interfaces;

// An interface is a contract: method signatures, no instance fields, and no constructor.
// A method declared here is public. A class implements the interface and writes the body.
// Staff and Invoice both promise calculatePay() without extending one shared class.
public interface Payable {
    double calculatePay();
}

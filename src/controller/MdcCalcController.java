package controller;

public class MdcCalcController {

	public MdcCalcController() {}
	
	public int mdcCalc(int x, int y) {
		if (x == y) {
            return x;
        }
		
		if (x > y) {
            return mdcCalc(x - y, y);
        }
		
		else {
			return mdcCalc(y, x);
		}
	}
}

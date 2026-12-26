package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public int randomNum() throws Exception
	{Random random=new Random();
		int data=random.nextInt(10000);
		return data;
	}
	SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
	public String actdate()
	{
		Date obj=new Date();
		String actDate=sim.format(obj);
		
		return actDate;
	}public String reqdate() {
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH ,30);
		String reqdate=sim.format(cal.getTime());
		return reqdate;
		
	}
}

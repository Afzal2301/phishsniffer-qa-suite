package com.qa.dataproviders;

import com.qa.framework.models.RegistrationData;
import com.qa.framework.utils.JsonDataReader;
import org.testng.annotations.DataProvider;
import java.util.List;

public class RegistrationDataProvider {

    @DataProvider(name = "invalidRegistrations")
    public static Object[][] invalidRegistrations() {
        List<RegistrationData> list = JsonDataReader.readList("invalid-registrations.json", RegistrationData.class);
        Object[][] rows = new Object[list.size()][1];
        for (int i = 0; i < list.size(); i++) {
            rows[i][0] = list.get(i);
        }
        return rows;
    }
}

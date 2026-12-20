package creditdecision;

import java.util.ArrayList;

/*
 * ABSTRACTION (SOYUTLAMA)
 *
 * Politika kontrolleri icin ortak bir yapi tanimlanmistir.
 * Alt siniflar checkPolicies metodunu kendi kurallarina
 * gore uygulamak zorundadir.
 */

public abstract class PolicyControl {

    public abstract ArrayList<String> checkPolicies(
            CustomerApplication application,
            CustomerData customerData,
            double estimatedIncome,
            double creditLimit
    );
}
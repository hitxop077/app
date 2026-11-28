package org.npci.upi.security.services;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import org.npci.upi.security.pinactivitycomponent.OooOo;
import org.npci.upi.security.pinactivitycomponent.Oooo0;
import org.npci.upi.security.pinactivitycomponent.o000Oo0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CLServices {
    private static CLServices clServicesERUPEE = null;
    private static CLServices clServicesUPI = null;
    private static final String serviceTypeERupee = "ERUPEE";
    private static final String serviceTypeUpi = "UPI";
    private CLRemoteService.Stub cLRemoteServiceProvider;
    private OooOo clRemoteService;
    private final ServiceConnectionStatusNotifier notifier;
    private final String serviceType;

    private CLServices(Context context, ServiceConnectionStatusNotifier serviceConnectionStatusNotifier, String str) {
        this.serviceType = str;
        this.notifier = serviceConnectionStatusNotifier;
        OooOo oooOo = new OooOo(context, str);
        this.clRemoteService = oooOo;
        this.cLRemoteServiceProvider = oooOo.OooO00o;
    }

    public static CLServices getClServicesInstance() {
        return getClServicesInstance("UPI");
    }

    public static void initService(Context context, ServiceConnectionStatusNotifier serviceConnectionStatusNotifier) {
        initService(context, serviceConnectionStatusNotifier, "UPI");
    }

    public static String isDeviceSupported(Context context) {
        o000Oo0.OooO00o("isDeviceSupported Called");
        return Oooo0.OooO0Oo().OooO00o(context);
    }

    public void execute(String str) {
        o000Oo0.OooO00o("Common Library Callback Called");
        try {
            this.cLRemoteServiceProvider.execute(str);
        } catch (Exception e10) {
            o000Oo0.OooO0O0("RemoteException in Common Library Callback " + e10.getLocalizedMessage());
        }
    }

    public String getBalance(String str, String str2, String str3) {
        o000Oo0.OooO00o("getBalance Called");
        try {
            return this.cLRemoteServiceProvider.getBalance(str, str2, str3);
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in getBalance " + e10.getLocalizedMessage());
            return "";
        }
    }

    public String getChallenge(String str, String str2) {
        o000Oo0.OooO00o("getChallenge Called");
        if (str == null || str.trim().isEmpty() || str2 == null || str2.trim().isEmpty()) {
            o000Oo0.OooO00o("In-sufficient arguments provided");
            return null;
        }
        try {
            return this.cLRemoteServiceProvider.getChallenge(str, str2);
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in getChallenge " + e10.getLocalizedMessage());
            return null;
        }
    }

    public String getClVersion() {
        try {
            return this.cLRemoteServiceProvider.getClVersion();
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in getClVersion " + e10.getLocalizedMessage());
            return null;
        }
    }

    public String getConsentData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        o000Oo0.OooO00o("getConsentData Called");
        if (str.trim().isEmpty() || str2.trim().isEmpty() || str3.trim().isEmpty() || str4.trim().isEmpty() || str5.trim().isEmpty() || str6.trim().isEmpty() || str7.trim().isEmpty() || str8.trim().isEmpty()) {
            o000Oo0.OooO00o("In-sufficient arguments provided");
            return null;
        }
        try {
            return this.cLRemoteServiceProvider.getConsentData(str, str2, str3, str4, str5, str6, str7, str8);
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in getConsentData " + e10.getLocalizedMessage());
            return null;
        }
    }

    public void getCredential(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, CLRemoteResultReceiver cLRemoteResultReceiver) {
        o000Oo0.OooO00o("getCredential Called");
        try {
            this.cLRemoteServiceProvider.getCredential(str, str2, str3, str4, str5, str6, str7, str8, CLResultReceiver.Stub.asInterface(cLRemoteResultReceiver.getBinder()));
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in getCredential " + e10.getLocalizedMessage());
        }
    }

    public Intent getCredentialIntent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, CLRemoteResultReceiver cLRemoteResultReceiver) {
        o000Oo0.OooO00o("getCredentialIntent Called");
        try {
            return this.cLRemoteServiceProvider.getCredentialIntent(str, str2, str3, str4, str5, str6, str7, str8, CLResultReceiver.Stub.asInterface(cLRemoteResultReceiver.getBinder()));
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in getCredentialIntent " + e10.getLocalizedMessage());
            return null;
        }
    }

    public String getInitialSecret(String str, String str2) {
        if (str == null || str.trim().isEmpty() || str2 == null || str2.trim().isEmpty()) {
            o000Oo0.OooO00o("In-sufficient arguments provided");
            return null;
        }
        try {
            return this.cLRemoteServiceProvider.getChallenge(str, str2);
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in getInitialSecret " + e10.getLocalizedMessage());
            return null;
        }
    }

    public String isBound(String str, String str2, String str3) {
        o000Oo0.OooO00o("isBound Called");
        try {
            return this.cLRemoteServiceProvider.isBound(str, str2, str3);
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in isBound " + e10.getLocalizedMessage());
            return null;
        }
    }

    public String isOfflineSupported() {
        o000Oo0.OooO00o("isOfflineSupported Called");
        try {
            return this.cLRemoteServiceProvider.isOfflineSupported();
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in isOfflineSupported " + e10.getLocalizedMessage());
            return "";
        }
    }

    public String offlineTxnFlow(String str, String str2, String str3, String str4, String str5) {
        o000Oo0.OooO00o("offlineTxnFlow Called");
        try {
            return this.cLRemoteServiceProvider.offlineTxnFlow(str, str2, str3, str4, str5);
        } catch (Exception e10) {
            o000Oo0.OooO0O0("RemoteException in offlineTxnFlow " + e10.getLocalizedMessage());
            return "";
        }
    }

    public boolean registerApp(String str, String str2, String str3, String str4, String str5) {
        o000Oo0.OooO00o("registerApp Called");
        if (str == null || str.trim().isEmpty() || str2 == null || str2.trim().isEmpty() || str3 == null || str3.trim().isEmpty() || str4 == null || str4.trim().isEmpty() || str5 == null || str4.trim().isEmpty()) {
            o000Oo0.OooO00o("In-sufficient arguments provided");
            return false;
        }
        try {
            return this.cLRemoteServiceProvider.registerApp(str, str2, str3, str4, str5);
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in registerApp " + e10.getLocalizedMessage());
            return false;
        }
    }

    public boolean registerDeviceBinding(String str, String str2, String str3, String str4, String str5) {
        o000Oo0.OooO00o("registerDeviceBinding Called");
        if (str == null || str.trim().isEmpty() || str2 == null || str2.trim().isEmpty() || str3 == null || str3.trim().isEmpty() || str4 == null || str4.trim().isEmpty() || str5 == null || str4.trim().isEmpty()) {
            o000Oo0.OooO00o("In-sufficient arguments provided");
            return false;
        }
        try {
            return this.cLRemoteServiceProvider.registerApp(str, str2, str3, str4, str5);
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in registerDeviceBinding " + e10.getLocalizedMessage());
            return false;
        }
    }

    public boolean registerState(String str, String str2, String str3, String str4) {
        o000Oo0.OooO00o("registerState Called");
        try {
            return this.cLRemoteServiceProvider.registerState(str, str2, str3, str4);
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in registerState " + e10.getLocalizedMessage());
            return false;
        }
    }

    public boolean registerVaultOnboarding(String str, String str2, String str3, String str4) {
        o000Oo0.OooO00o("registerVaultOnboarding Called");
        try {
            return this.cLRemoteServiceProvider.registerVaultOnboarding(str, str2, str3, str4);
        } catch (Exception e10) {
            o000Oo0.OooO0O0("RemoteException in registerVaultOnboarding " + e10.getLocalizedMessage());
            return false;
        }
    }

    public boolean removeBioAuthData(String str, String str2, String str3, String str4) {
        o000Oo0.OooO00o("removeBioAuthData Called");
        try {
            return this.cLRemoteServiceProvider.removeBioAuthData(str, str2, str3, str4);
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in removeBioAuthData " + e10.getLocalizedMessage());
            return false;
        }
    }

    public boolean unBindDevice(String str, String str2, String str3) {
        o000Oo0.OooO00o("unBindDevice Called");
        try {
            return this.cLRemoteServiceProvider.unBindDevice(str, str2, str3);
        } catch (RemoteException e10) {
            o000Oo0.OooO0O0("RemoteException in unBindDevice " + e10.getLocalizedMessage());
            return false;
        }
    }

    public void unbindService() {
        if (this.serviceType.equals("UPI")) {
            clServicesUPI = null;
        } else if (this.serviceType.equals(serviceTypeERupee)) {
            clServicesERUPEE = null;
        }
        this.clRemoteService = null;
        this.cLRemoteServiceProvider = null;
        this.notifier.serviceDisconnected();
    }

    public static CLServices getClServicesInstance(String str) {
        return str.equals(serviceTypeERupee) ? clServicesERUPEE : clServicesUPI;
    }

    public static void initService(Context context, ServiceConnectionStatusNotifier serviceConnectionStatusNotifier, String str) {
        if ((clServicesUPI != null && str.equals("UPI")) || (clServicesERUPEE != null && str.equals(serviceTypeERupee))) {
            throw new RuntimeException("Service already initiated");
        }
        if (str.equals("UPI")) {
            CLServices cLServices = new CLServices(context, serviceConnectionStatusNotifier, str);
            clServicesUPI = cLServices;
            serviceConnectionStatusNotifier.serviceConnected(cLServices);
        } else if (str.equals(serviceTypeERupee)) {
            CLServices cLServices2 = new CLServices(context, serviceConnectionStatusNotifier, str);
            clServicesERUPEE = cLServices2;
            serviceConnectionStatusNotifier.serviceConnected(cLServices2);
        }
    }
}

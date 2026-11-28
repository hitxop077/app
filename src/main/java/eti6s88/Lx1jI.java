package eti6s88;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI implements WebMessageBoundaryInterface {
    public static final String[] eszJ2B0a = {"WEB_MESSAGE_ARRAY_BUFFER"};

    public static ysf3a8.AAnYcst aXYSYCVY(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        ysf3a8.RFQ3AA8[] rfq3aa8ArrEszJ2B0a = eszJ2B0a(webMessageBoundaryInterface.getPorts());
        if (!SFMiYa.wtGiK9b.zDWsfFRp()) {
            return new ysf3a8.AAnYcst(webMessageBoundaryInterface.getData(), rfq3aa8ArrEszJ2B0a);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) Ht.MY3jR.eszJ2B0a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new ysf3a8.AAnYcst(webMessagePayloadBoundaryInterface.getAsString(), rfq3aa8ArrEszJ2B0a);
        }
        if (type != 1) {
            return null;
        }
        return new ysf3a8.AAnYcst(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), rfq3aa8ArrEszJ2B0a);
    }

    public static ysf3a8.RFQ3AA8[] eszJ2B0a(InvocationHandler[] invocationHandlerArr) {
        ysf3a8.RFQ3AA8[] rfq3aa8Arr = new ysf3a8.RFQ3AA8[invocationHandlerArr.length];
        for (int i10 = 0; i10 < invocationHandlerArr.length; i10++) {
            rfq3aa8Arr[i10] = new VVpVRy(invocationHandlerArr[i10]);
        }
        return rfq3aa8Arr;
    }
}

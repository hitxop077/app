package net.one97.paytm.cllibsdk.hawkeye;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.cllibsdk.helper.CllibSdkAppCommunicator;
import net.one97.paytm.cllibsdk.helper.ICllibSdkListener;
import p497q7.SFMiYa;
import wndzh.MY3jR;
import wndzh.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/cllibsdk/hawkeye/CLlibHawkeyeEventBuilder;", "", "<init>", "()V", "customMessage", "", "screenName", "flow", "sender", "receiver", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "setCustomMessage", "setScreenName", "setFlow", "setSender", "setReceiver", "setVerticalId", "getCustomMessage", "getScreenName", "getFlow", "getReceiver", "getSender", "getVerticalId", "pushHawkEyeEvent", "", "context", "Landroid/content/Context;", "cl-lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CLlibHawkeyeEventBuilder {
    private String customMessage;
    private String flow;
    private String receiver;
    private String screenName;
    private String sender;
    private String verticalId;

    public final String getCustomMessage() {
        return this.customMessage;
    }

    public final String getFlow() {
        return this.flow;
    }

    public final String getReceiver() {
        return this.receiver;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final String getSender() {
        return this.sender;
    }

    public final String getVerticalId() {
        return this.verticalId;
    }

    public final void pushHawkEyeEvent(Context context) throws MY3jR {
        if (context == null) {
            return;
        }
        try {
            context.toString();
            getCustomMessage();
            getScreenName();
            getFlow();
        } catch (MY3jR e10) {
            e10.getMessage();
            throw e10;
        } catch (Exception e11) {
            new RFQ3AA8("Failed to build hawkeye event: " + e11.getMessage(), e11).getMessage();
        }
        ICllibSdkListener clibListener = CllibSdkAppCommunicator.getClibListener();
        if (clibListener != null) {
            clibListener.pushHawkEyeEvent(context, this);
        }
    }

    public final CLlibHawkeyeEventBuilder setCustomMessage(String customMessage) {
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        this.customMessage = customMessage;
        return this;
    }

    public final CLlibHawkeyeEventBuilder setFlow(String flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.flow = flow;
        return this;
    }

    public final CLlibHawkeyeEventBuilder setReceiver(String receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        this.receiver = receiver;
        return this;
    }

    public final CLlibHawkeyeEventBuilder setScreenName(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.screenName = screenName;
        return this;
    }

    public final CLlibHawkeyeEventBuilder setSender(String sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        this.sender = sender;
        return this;
    }

    public final CLlibHawkeyeEventBuilder setVerticalId(String verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.verticalId = verticalId;
        return this;
    }
}

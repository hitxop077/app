package net.one97.storefront.utils;

import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@ExcludeFromJacocoGeneratedReport
public class PulseImageCallback<T> implements B7.RFQ3AA8 {
    public static final String TAG = "PulseImageCallback";
    private final String imageUrl;
    private final Item item;
    private final long requestedTime = System.currentTimeMillis();
    private final CJRCommonNetworkCall.VerticalId verticalName;

    public PulseImageCallback(Item item, String str, CJRCommonNetworkCall.VerticalId verticalId) {
        this.item = item;
        this.imageUrl = str;
        this.verticalName = verticalId;
    }

    private static String getQueryParam(Uri uri, String str) {
        return uri != null ? uri.getQueryParameter(str) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$logPulseForImage$0(long j10, int i10, String str, Item item, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("flowName", "image_download_callback");
            jSONObject2.put("traceEndTime", j10);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("recents_size", i10);
            jSONObject3.put(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, str);
            jSONObject3.put("type", item.getParentType());
            jSONObject3.put("source", str2);
            jSONObject3.put("item_url", item.getmImageUrl());
            jSONObject3.put("status", str3);
            CJRCommonNetworkCall.VerticalId verticalId = this.verticalName;
            jSONObject3.put("customType", verticalId == null ? "None" : verticalId.name());
            jSONObject2.put("traceDynamicAttributes", jSONObject3);
            jSONObject.put("perfData", jSONObject2);
            SFArtifact.getInstance().getCommunicationListener().logPayloadOnKibana(jSONObject.toString(), PBHawkeyeErrorHandler.PERF_LOG);
        } catch (Exception unused) {
        }
    }

    private void logPulseForImage(final Item item, final String str, final long j10, final String str2, final int i10, final String str3) {
        if (shouldLogToPulse(str)) {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.storefront.utils.I1KGSb0S
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$logPulseForImage$0(j10, i10, str3, item, str, str2);
                }
            });
        }
    }

    private boolean shouldLogToPulse(String str) {
        Item item;
        CJRCommonNetworkCall.VerticalId verticalId = this.verticalName;
        return (verticalId == null || verticalId != CJRCommonNetworkCall.VerticalId.HOME || (item = this.item) == null || item.getParentType() == null || !this.item.getParentType().contains(SFConstants.BANNER_TYPE) || str == null || !str.equalsIgnoreCase("remote")) ? false : true;
    }

    @Override // B7.RFQ3AA8
    public void onError(Exception exc) {
        logPulseForImage(this.item, AddMoneyConstants.THIRD_PARTY_ERROR, System.currentTimeMillis() - this.requestedTime, this.imageUrl, 0, AddMoneyConstants.THIRD_PARTY_ERROR);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // B7.RFQ3AA8
    public void onSuccess(T t10, B7.LNd998w lNd998w) {
        int allocationByteCount;
        String str;
        int iRjljd6i;
        int i10;
        String str2;
        String strName;
        if (!(t10 instanceof BitmapDrawable)) {
            if (t10 instanceof ufnph8.RFQ3AA8) {
                iRjljd6i = ((ufnph8.RFQ3AA8) t10).rjljd6i();
            } else {
                if (t10 instanceof ffhdx.Lx1jI) {
                    ffhdx.Lx1jI lx1jI = (ffhdx.Lx1jI) t10;
                    if (SFUtils.INSTANCE.isGif(lx1jI)) {
                        iRjljd6i = lx1jI.rjljd6i();
                    }
                }
                allocationByteCount = 0;
                str = "";
            }
            i10 = iRjljd6i;
            str2 = "gif";
            Item item = this.item;
            if (lNd998w != null) {
                strName = lNd998w.name();
            } else {
                strName = null;
            }
            logPulseForImage(item, strName, System.currentTimeMillis() - this.requestedTime, this.imageUrl, i10, str2);
        }
        allocationByteCount = ((BitmapDrawable) t10).getBitmap().getAllocationByteCount();
        str = "bitmap";
        i10 = allocationByteCount;
        str2 = str;
        Item item2 = this.item;
        if (lNd998w != null) {
            strName = lNd998w.name();
        } else {
            strName = null;
        }
        logPulseForImage(item2, strName, System.currentTimeMillis() - this.requestedTime, this.imageUrl, i10, str2);
    }
}

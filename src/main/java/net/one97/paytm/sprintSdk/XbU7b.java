package net.one97.paytm.sprintSdk;

import android.content.Context;
import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.cache.CacheDataResponse;
import com.paytm.sprint.sdk.cache.CacheRequest;
import com.paytm.sprint.sdk.cache.CacheType;
import com.paytm.sprint.sdk.cache.SprintCacheDataDelegate;
import com.paytm.sprint.sdk.sdui.platform.PlatformJsonLoader;
import java.io.File;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class XbU7b implements SprintCacheDataDelegate {
    public final Map aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XbU7b.this.fetch((CacheRequest) null, this);
        }
    }

    @Override // com.paytm.sprint.sdk.cache.SprintCacheDataDelegate
    public Object fetch(String str, Continuation continuation) {
        return SprintCacheDataDelegate.DefaultImpls.fetch(this, str, continuation);
    }

    @Override // com.paytm.sprint.sdk.cache.SprintCacheDataDelegate
    public Object update(CacheRequest cacheRequest, String str, Continuation continuation) {
        String tag = cacheRequest.getTag();
        if (tag == null) {
            return ResponseResult.INSTANCE.success(Unit.INSTANCE);
        }
        String str2 = tag + ".json";
        try {
            File file = new File(this.eszJ2B0a.getFilesDir(), "sprint_cache");
            file.mkdirs();
            FilesKt.writeText$default(new File(file, str2), str, null, 2, null);
            return ResponseResult.INSTANCE.success(Unit.INSTANCE);
        } catch (Exception e10) {
            return ResponseResult.INSTANCE.failure(e10);
        }
    }

    public XbU7b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("p_l_light", "profile_settings_layout.json"), TuplesKt.to("post_payment_conversion_details_layout", "conversion_details_layout.json"), TuplesKt.to("p_l_dark", "profile_settings_layout.json"), TuplesKt.to("p_d_light", "profile_settings_data.json"), TuplesKt.to("p_d_dark", "profile_settings_data_dark.json"), TuplesKt.to("psp_l_light", "profile_settings_logout_popup.json"), TuplesKt.to("psp_l_dark", "profile_settings_logout_popup_dark.json"), TuplesKt.to("fl_l_light", "flyout_logout_layout.json"), TuplesKt.to("fl_l_dark", "flyout_logout_layout.json"), TuplesKt.to("fl_d_light", "flyout_logout_data.json"), TuplesKt.to("fl_d_dark", AKXHYEfN.abgAZOGJd), TuplesKt.to("ol_l_light", "sprint-auth/oauth_login.layout.json"), TuplesKt.to("ol_l_dark", "sprint-auth/oauth_login.layout.json"), TuplesKt.to("ol_d_light", "sprint-auth/oauth_login.data.json"), TuplesKt.to("ol_d_dark", "sprint-auth/oauth_login.data.json"), TuplesKt.to("ocp_l_light", "sprint-auth/oauth_login_country_picker.layout.json"), TuplesKt.to("ocp_l_dark", "sprint-auth/oauth_login_country_picker.layout.json"), TuplesKt.to("ocp_d_light", "sprint-auth/oauth_login_country_picker.data.json"), TuplesKt.to("ocp_d_dark", "sprint-auth/oauth_login_country_picker.data.json"));
        mapMutableMapOf.putAll(net.one97.paytm.moneytransfer.sprint.bioauth.MY3jR.eszJ2B0a.dUI84());
        this.aXYSYCVY = mapMutableMapOf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.sprint.sdk.cache.SprintCacheDataDelegate
    public Object fetch(CacheRequest cacheRequest, Continuation continuation) {
        MY3jR mY3jR;
        String url;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object objLoadJsonByName = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objLoadJsonByName);
                if (cacheRequest.getTag() != null) {
                    try {
                        File file = new File(this.eszJ2B0a.getFilesDir(), "sprint_cache/" + cacheRequest.getTag() + ".json");
                        if (file.exists() && file.length() > 0) {
                            return ResponseResult.INSTANCE.success(new CacheDataResponse(FilesKt.readText$default(file, null, 1, null), CacheType.NETWORK_CACHE));
                        }
                    } catch (Exception unused) {
                    }
                }
                if (cacheRequest.getTag() != null && this.aXYSYCVY.containsKey(cacheRequest.getTag())) {
                    url = (String) this.aXYSYCVY.get(cacheRequest.getTag());
                } else {
                    if (cacheRequest.getUrl().length() <= 0) {
                        return ResponseResult.INSTANCE.failure(new Exception("No cache available: tag=" + cacheRequest.getTag() + ", url=" + cacheRequest.getUrl()));
                    }
                    url = cacheRequest.getUrl();
                }
                if (url == null || StringsKt.startsWith$default(url, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(url, "https://", false, 2, (Object) null)) {
                    return ResponseResult.INSTANCE.failure(new Exception("No local cache available for network URL: " + cacheRequest.getUrl()));
                }
                PlatformJsonLoader platformJsonLoader = PlatformJsonLoader.INSTANCE;
                mY3jR.label = 1;
                objLoadJsonByName = platformJsonLoader.loadJsonByName(url, mY3jR);
                if (objLoadJsonByName == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLoadJsonByName);
            }
            return ResponseResult.INSTANCE.success(new CacheDataResponse((String) objLoadJsonByName, CacheType.BUNDLE));
        } catch (Exception e10) {
            return ResponseResult.INSTANCE.failure(e10);
        }
    }
}

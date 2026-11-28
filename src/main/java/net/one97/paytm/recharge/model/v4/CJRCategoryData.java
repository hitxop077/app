package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.recharge.model.IJRRechargeDataModel;
import net.one97.paytm.recharge.model.utility.v2.TopLevelCategoryHeader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bK\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b;\b\u0086\b\u0018\u00002\u00020\u0001BÑ\u0004\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0012\b\u0002\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\u001a\b\u0002\u0010#\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010$\u0018\u00010$\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000b\u0012\u0012\b\u0002\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u00010\u0003\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000105\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0000\u0012\u0016\b\u0002\u00107\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020908\u0012\b\b\u0002\u0010:\u001a\u00020\u0006\u0012\b\b\u0002\u0010;\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010<\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\u0003\u0012\b\b\u0002\u0010>\u001a\u00020\u0006\u0012\b\b\u0002\u0010?\u001a\u00020\u0006¢\u0006\u0004\b@\u0010AJ\t\u0010\u0088\u0001\u001a\u00020\u000bH\u0016J\u0007\u0010h\u001a\u00030\u0089\u0001J\u0007\u0010\u0005\u001a\u00030\u0089\u0001J\u0010\u0010\u008c\u0001\u001a\u00030\u008d\u00012\u0006\u00106\u001a\u00020\u0000J\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0000J\u0011\u0010\u008f\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u0090\u0001\u001a\u000209J\u0012\u0010\u0091\u0001\u001a\u0004\u0018\u0001092\u0007\u0010\u0092\u0001\u001a\u00020\u000bJ\u0011\u0010\u0093\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u0092\u0001\u001a\u00020\u000bJ\b\u0010\u0094\u0001\u001a\u00030\u008d\u0001J\u0012\u0010\u0095\u0001\u001a\u0004\u0018\u0001012\u0007\u0010\u0092\u0001\u001a\u00020\u000bJ\u0019\u0010\u0096\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0097\u0001\u0018\u00010\u00032\u0007\u0010\u0092\u0001\u001a\u00020\u000bJ\u0013\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u00012\u0007\u0010\u0092\u0001\u001a\u00020\u000bJ+\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0097\u00012\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u009b\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u0001\u0018\u00010\u0003H\u0002J\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009d\u0001J\u0018\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u00012\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0002J\f\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u0001H\u0002J\u0016\u0010 \u0001\u001a\u0004\u0018\u0001012\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010¡\u0001\u001a\u00030\u0089\u0001J\b\u0010¢\u0001\u001a\u00030£\u0001J\u0007\u0010¤\u0001\u001a\u00020\u000bJ\t\u0010¥\u0001\u001a\u0004\u0018\u00010\u000bJ\u0007\u0010¦\u0001\u001a\u00020\u000bJ\n\u0010§\u0001\u001a\u0005\u0018\u00010£\u0001J\b\u0010¨\u0001\u001a\u00030\u0089\u0001J\b\u0010©\u0001\u001a\u00030\u0089\u0001J\u0013\u0010ª\u0001\u001a\u00030\u0089\u00012\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000bJ\t\u0010«\u0001\u001a\u0004\u0018\u00010\u000bJ\u0007\u0010¬\u0001\u001a\u00020\u000bJ\u0014\u0010\u00ad\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010®\u0001\u001a\u0004\u0018\u00010\u0006HÂ\u0003¢\u0006\u0002\u0010FJ\u0011\u0010¯\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010FJ\u0011\u0010°\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010FJ\u0014\u0010±\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010²\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0014\u0010³\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0003HÆ\u0003J\f\u0010´\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010µ\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010¶\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010·\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010¸\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010¹\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\f\u0010º\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010»\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010¼\u0001\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u0011\u0010½\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010FJ\u0011\u0010¾\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010¿\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010À\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\f\u0010Á\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010Â\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010Ã\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010Ä\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0002\u0010aJ\u001c\u0010Å\u0001\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010$\u0018\u00010$HÆ\u0003J\u0011\u0010Æ\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010Ç\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010È\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010É\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010Ê\u0001\u001a\u0004\u0018\u00010+HÆ\u0003J\u0011\u0010Ë\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010Ì\u0001\u001a\u0004\u0018\u00010.HÆ\u0003J\f\u0010Í\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0014\u0010Î\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u00010\u0003HÆ\u0003J\f\u0010Ï\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010Ð\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010Ñ\u0001\u001a\u0004\u0018\u000105HÆ\u0003J\f\u0010Ò\u0001\u001a\u0004\u0018\u00010\u0000HÆ\u0003J\u0018\u0010Ó\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020908HÆ\u0003J\n\u0010Ô\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010Õ\u0001\u001a\u00020\u0006HÆ\u0003J\u0012\u0010Ö\u0001\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\u0003HÆ\u0003J\n\u0010×\u0001\u001a\u00020\u0006HÂ\u0003J\n\u0010Ø\u0001\u001a\u00020\u0006HÆ\u0003JÚ\u0004\u0010Ù\u0001\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0012\b\u0002\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\u001a\b\u0002\u0010#\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010$\u0018\u00010$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000b2\u0012\b\u0002\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u00010\u00032\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00104\u001a\u0004\u0018\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00002\u0016\b\u0002\u00107\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u000209082\b\b\u0002\u0010:\u001a\u00020\u00062\b\b\u0002\u0010;\u001a\u00020\u00062\u0010\b\u0002\u0010<\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\u00032\b\b\u0002\u0010>\u001a\u00020\u00062\b\b\u0002\u0010?\u001a\u00020\u0006HÆ\u0001¢\u0006\u0003\u0010Ú\u0001J\u0016\u0010Û\u0001\u001a\u00030\u0089\u00012\t\u0010Ü\u0001\u001a\u0004\u0018\u00010\u0004HÖ\u0003J\n\u0010Ý\u0001\u001a\u00020\u0006HÖ\u0001R \u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010DR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010D\u001a\u0004\bG\u0010FR \u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010CR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR \u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010CR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010JR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010JR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010JR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010JR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010JR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010D\u001a\u0004\bU\u0010FR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010D\u001a\u0004\bX\u0010FR\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010D\u001a\u0004\bY\u0010FR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010JR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u0010JR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010JR\u0018\u0010 \u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010JR\"\u0010!\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010d\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR0\u0010#\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010$\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010C\"\u0004\bf\u0010gR\u001a\u0010&\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010D\u001a\u0004\bh\u0010FR\u0018\u0010'\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bi\u0010JR\u0018\u0010(\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bj\u0010TR\u0018\u0010)\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bk\u0010JR\u0018\u0010*\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u001a\u0010,\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010D\u001a\u0004\bn\u0010FR\u0018\u0010-\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bo\u0010pR\u0018\u0010/\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bq\u0010JR \u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\br\u0010CR\u0018\u00102\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bs\u0010JR\u0018\u00103\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bt\u0010JR\u0018\u00104\u001a\u0004\u0018\u0001058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bu\u0010vR \u00106\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR,\u00107\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u000209088\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R!\u0010:\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\"\u0010;\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0083\u0001\u0010\u0080\u0001\"\u0006\b\u0084\u0001\u0010\u0082\u0001R\u001f\u0010<\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010CR\u0010\u0010>\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\"\u0010?\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0086\u0001\u0010\u0080\u0001\"\u0006\b\u0087\u0001\u0010\u0082\u0001R\u0015\u0010\u008a\u0001\u001a\u00030\u0089\u00018F¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006Þ\u0001"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRCategoryData;", "Lnet/one97/paytm/recharge/model/IJRRechargeDataModel;", "bottomStripUtilities", "", "", "showFastForward", "", "showUpgrade", "groupingCollapsible", "applicableCities", "displayName", "", "relatedCategories", "Lnet/one97/paytm/recharge/model/v4/CJRRelatedCategory;", SFMiYa.UTILITY_KEY_DESCRIPTION, "disclaimerHtml", "metaDescription", "fastForwardText", "disclaimerFastForward", "protectionUrl", "Lnet/one97/paytm/recharge/model/v4/CJRProtectionUrl;", "alert", "showHelp", "buttonObject", "Lnet/one97/paytm/recharge/model/v4/CJRUtilityButtonObjectV4;", "recentsPrefill", "skipDeals", "disclaimer", "topLevelCategoryHeader", "Lnet/one97/paytm/recharge/model/utility/v2/TopLevelCategoryHeader;", "extraDescription", "categoryHeader", "canonicalUrl", "categoryId", "", "aggrAttrs", "", "Lnet/one97/paytm/recharge/model/v4/CJRAggrAttrsItem;", SFMiYa.RECHARGE_DEALS_FAST_FORWARD, "message", "logoUrl", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "metaInfo", "Lnet/one97/paytm/recharge/model/v4/CJRMetaInfo;", "staticForm", "groupings", "Lnet/one97/paytm/recharge/model/v4/CJRGroupings;", "metaTitle", "attributes", "Lnet/one97/paytm/recharge/model/v4/GroupAttributesItem;", "gaKey", "metaKeyword", "extnAttrs", "Lnet/one97/paytm/recharge/model/v4/CJRExtensionAttributes;", "nextLevelGroupingData", "selectedGroupItemHashMap", "", "Lnet/one97/paytm/recharge/model/v4/CJRSelectedGroupItem;", "statusCode", "groupLevel", "inputFields", "Lnet/one97/paytm/recharge/model/v4/CJRInputFieldsItem;", "_productListInLastGrouping", "cachedLangId", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/recharge/model/v4/CJRProtectionUrl;Ljava/lang/Object;Ljava/lang/Integer;Lnet/one97/paytm/recharge/model/v4/CJRUtilityButtonObjectV4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lnet/one97/paytm/recharge/model/utility/v2/TopLevelCategoryHeader;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lnet/one97/paytm/recharge/model/v4/CJRMetaInfo;Ljava/lang/Integer;Lnet/one97/paytm/recharge/model/v4/CJRGroupings;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/recharge/model/v4/CJRExtensionAttributes;Lnet/one97/paytm/recharge/model/v4/CJRCategoryData;Ljava/util/Map;IILjava/util/List;II)V", "getBottomStripUtilities", "()Ljava/util/List;", "Ljava/lang/Integer;", "getShowUpgrade", "()Ljava/lang/Integer;", "getGroupingCollapsible", "getApplicableCities", "getDisplayName", "()Ljava/lang/String;", "getRelatedCategories", "getDescription", "getDisclaimerHtml", "getMetaDescription", "getFastForwardText", "getDisclaimerFastForward", "getProtectionUrl", "()Lnet/one97/paytm/recharge/model/v4/CJRProtectionUrl;", "getAlert", "()Ljava/lang/Object;", "getShowHelp", "getButtonObject", "()Lnet/one97/paytm/recharge/model/v4/CJRUtilityButtonObjectV4;", "getRecentsPrefill", "getSkipDeals", "getDisclaimer", "getTopLevelCategoryHeader", "()Lnet/one97/paytm/recharge/model/utility/v2/TopLevelCategoryHeader;", "getExtraDescription", "getCategoryHeader", "getCanonicalUrl", "getCategoryId", "()Ljava/lang/Long;", "setCategoryId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getAggrAttrs", "setAggrAttrs", "(Ljava/util/List;)V", "getDealsFastForward", "getMessage", "getLogoUrl", "getVerticalId", "getMetaInfo", "()Lnet/one97/paytm/recharge/model/v4/CJRMetaInfo;", "getStaticForm", "getGroupings", "()Lnet/one97/paytm/recharge/model/v4/CJRGroupings;", "getMetaTitle", "getAttributes", "getGaKey", "getMetaKeyword", "getExtnAttrs", "()Lnet/one97/paytm/recharge/model/v4/CJRExtensionAttributes;", "getNextLevelGroupingData", "()Lnet/one97/paytm/recharge/model/v4/CJRCategoryData;", "setNextLevelGroupingData", "(Lnet/one97/paytm/recharge/model/v4/CJRCategoryData;)V", "getSelectedGroupItemHashMap", "()Ljava/util/Map;", "setSelectedGroupItemHashMap", "(Ljava/util/Map;)V", "getStatusCode", "()I", "setStatusCode", "(I)V", "getGroupLevel", "setGroupLevel", "getInputFields", "getCachedLangId", "setCachedLangId", "toString", "", "isProductListInLastGrouping", "()Z", "setNextGroupingData", "", "getLastGroupingData", "addItemToSelectedHashMap", "selectedGroupItem", "getSelectedGroupItem", "groupName", "removeItemFromSelectedHashMap", "removeAllSelections", "getGroupFieldV2", "getGroupingItemList", "Lnet/one97/paytm/recharge/model/v4/CJRAggsItem;", "getGroupingItem", "getSelectedAggsItem", "selectedValue", "aggs", "getNextGroupItemData", "Lnet/one97/paytm/recharge/model/v4/CJRNextGroupData;", "getNextValidGroupItemData", "aggItem", "getGroupAttributesItemWithName", "isGroupAPICallRequired", "getFilterJSON", "Lorg/json/JSONArray;", "getSelectedItemsParams", "getGroupInputFieldValuesForGA", "getURLQueryParams", "getNextGroupingJSONArray", "isRecentsPreFillEnabled", "isPreFillFirstRecentEnabled", "isGroupPresentInCategory", "getGAEventCategory", "getGAEventScreenName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/recharge/model/v4/CJRProtectionUrl;Ljava/lang/Object;Ljava/lang/Integer;Lnet/one97/paytm/recharge/model/v4/CJRUtilityButtonObjectV4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lnet/one97/paytm/recharge/model/utility/v2/TopLevelCategoryHeader;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lnet/one97/paytm/recharge/model/v4/CJRMetaInfo;Ljava/lang/Integer;Lnet/one97/paytm/recharge/model/v4/CJRGroupings;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/recharge/model/v4/CJRExtensionAttributes;Lnet/one97/paytm/recharge/model/v4/CJRCategoryData;Ljava/util/Map;IILjava/util/List;II)Lnet/one97/paytm/recharge/model/v4/CJRCategoryData;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRCategoryData extends IJRRechargeDataModel {

    @SerializedName("productListInLastGrouping")
    private final int _productListInLastGrouping;

    @SerializedName("aggrAttrs")
    private List<List<CJRAggrAttrsItem>> aggrAttrs;

    @SerializedName("alert")
    private final Object alert;

    @SerializedName("applicableCities")
    private final List<Object> applicableCities;

    @SerializedName("attributes")
    private final List<GroupAttributesItem> attributes;

    @SerializedName("bottomStripUtilities")
    private final List<Object> bottomStripUtilities;

    @SerializedName("buttonObject")
    private final CJRUtilityButtonObjectV4 buttonObject;

    @SerializedName("cachedLangId")
    private int cachedLangId;

    @SerializedName("canonicalUrl")
    private final String canonicalUrl;

    @SerializedName("categoryHeader")
    private final String categoryHeader;

    @SerializedName("categoryId")
    private Long categoryId;

    @SerializedName(SFMiYa.RECHARGE_DEALS_FAST_FORWARD)
    private final Integer dealsFastForward;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private final String description;

    @SerializedName("disclaimer")
    private final String disclaimer;

    @SerializedName("disclaimerFastForward")
    private final String disclaimerFastForward;

    @SerializedName("disclaimerHtml")
    private final String disclaimerHtml;

    @SerializedName("displayName")
    private final String displayName;

    @SerializedName("extnAttrs")
    private final CJRExtensionAttributes extnAttrs;

    @SerializedName("extraDescription")
    private final String extraDescription;

    @SerializedName("fastForwardText")
    private final String fastForwardText;

    @SerializedName("gaKey")
    private final String gaKey;

    @SerializedName("groupLevel")
    private int groupLevel;

    @SerializedName("groupingCollapsible")
    private final Integer groupingCollapsible;

    @SerializedName("groupings")
    private final CJRGroupings groupings;

    @SerializedName("inputFields")
    private final List<CJRInputFieldsItem> inputFields;

    @SerializedName("logoUrl")
    private final Object logoUrl;

    @SerializedName("message")
    private final String message;

    @SerializedName("metaDescription")
    private final String metaDescription;

    @SerializedName("metaInfo")
    private final CJRMetaInfo metaInfo;

    @SerializedName("metaKeyword")
    private final String metaKeyword;

    @SerializedName("metaTitle")
    private final String metaTitle;

    @SerializedName("nextLevelGroupingData")
    private CJRCategoryData nextLevelGroupingData;

    @SerializedName("protectionUrl")
    private final CJRProtectionUrl protectionUrl;

    @SerializedName("recentsPrefill")
    private final Integer recentsPrefill;

    @SerializedName("relatedCategories")
    private final List<CJRRelatedCategory> relatedCategories;

    @SerializedName("selectedGroupItemHashMap")
    private Map<String, CJRSelectedGroupItem> selectedGroupItemHashMap;

    @SerializedName("showFastForward")
    private final Integer showFastForward;

    @SerializedName("showHelp")
    private final Integer showHelp;

    @SerializedName("showUpgrade")
    private final Integer showUpgrade;

    @SerializedName("skipDeals")
    private final Integer skipDeals;

    @SerializedName("staticForm")
    private final Integer staticForm;

    @SerializedName("statusCode")
    private int statusCode;

    @SerializedName("topLevelCategoryHeader")
    private final TopLevelCategoryHeader topLevelCategoryHeader;

    @SerializedName(SFMiYa.CST_NEW_FLOW_VERTICAL_ID)
    private final String verticalId;

    public CJRCategoryData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, 0, 0, -1, 4095, null);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final Integer getShowFastForward() {
        return this.showFastForward;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    private final int get_productListInLastGrouping() {
        return this._productListInLastGrouping;
    }

    private final GroupAttributesItem getGroupAttributesItemWithName(String groupName) {
        List<GroupAttributesItem> list = this.attributes;
        if (list != null) {
            for (GroupAttributesItem groupAttributesItem : list) {
                if (StringsKt.equals(groupAttributesItem != null ? groupAttributesItem.getName() : null, groupName, true)) {
                    return groupAttributesItem;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    private final CJRNextGroupData getNextValidGroupItemData(CJRAggsItem aggItem) {
        List<CJRAggsItem> aggs;
        List<CJRAggsItem> aggs2;
        List<CJRAggsItem> aggs3;
        GroupAttributesItem groupAttributesItemWithName = getGroupAttributesItemWithName(aggItem != null ? aggItem.getAggKey() : null);
        if (aggItem == null || (aggs = aggItem.getAggs()) == null || Intrinsics.compare(aggs.size(), 0) <= 0) {
            return null;
        }
        while (true) {
            List<CJRAggsItem> aggs4 = aggItem != null ? aggItem.getAggs() : null;
            if (aggs4 != null && !aggs4.isEmpty()) {
                Intrinsics.checkNotNull(aggItem);
                List<CJRAggsItem> aggs5 = aggItem.getAggs();
                Intrinsics.checkNotNull(aggs5);
                if (!StringsKt.equals$default(aggs5.get(0).getValue(), "N/A", false, 2, null)) {
                    if (groupAttributesItemWithName == null) {
                        break;
                    }
                    break;
                    break;
                }
            } else if (groupAttributesItemWithName == null || groupAttributesItemWithName.showField()) {
                break;
            }
            aggItem = (aggItem == null || (aggs3 = aggItem.getAggs()) == null) ? null : aggs3.get(0);
            groupAttributesItemWithName = getGroupAttributesItemWithName(aggItem != null ? aggItem.getAggKey() : null);
        }
        if (aggItem == null || (aggs2 = aggItem.getAggs()) == null || Intrinsics.compare(aggs2.size(), 0) <= 0) {
            return null;
        }
        return new CJRNextGroupData(this.groupLevel, aggItem.getAggKey(), getGroupAttributesItemWithName(aggItem.getAggKey()), aggItem.getAggs());
    }

    private final CJRAggsItem getSelectedAggsItem(String selectedValue, List<CJRAggsItem> aggs) {
        if (aggs != null) {
            for (CJRAggsItem cJRAggsItem : aggs) {
                if (selectedValue != null) {
                    if (StringsKt.equals(selectedValue, cJRAggsItem != null ? cJRAggsItem.getValue() : null, true)) {
                        return cJRAggsItem;
                    }
                }
            }
        }
        return null;
    }

    public final void addItemToSelectedHashMap(CJRSelectedGroupItem selectedGroupItem) {
        Intrinsics.checkNotNullParameter(selectedGroupItem, "selectedGroupItem");
        this.selectedGroupItemHashMap.put(selectedGroupItem.getGroupName(), selectedGroupItem);
    }

    public final List<Object> component1() {
        return this.bottomStripUtilities;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMetaDescription() {
        return this.metaDescription;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFastForwardText() {
        return this.fastForwardText;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDisclaimerFastForward() {
        return this.disclaimerFastForward;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CJRProtectionUrl getProtectionUrl() {
        return this.protectionUrl;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Object getAlert() {
        return this.alert;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getShowHelp() {
        return this.showHelp;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CJRUtilityButtonObjectV4 getButtonObject() {
        return this.buttonObject;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getRecentsPrefill() {
        return this.recentsPrefill;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getSkipDeals() {
        return this.skipDeals;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final TopLevelCategoryHeader getTopLevelCategoryHeader() {
        return this.topLevelCategoryHeader;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getExtraDescription() {
        return this.extraDescription;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getCategoryHeader() {
        return this.categoryHeader;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getCanonicalUrl() {
        return this.canonicalUrl;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Long getCategoryId() {
        return this.categoryId;
    }

    public final List<List<CJRAggrAttrsItem>> component25() {
        return this.aggrAttrs;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Integer getDealsFastForward() {
        return this.dealsFastForward;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Object getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getVerticalId() {
        return this.verticalId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getShowUpgrade() {
        return this.showUpgrade;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final CJRMetaInfo getMetaInfo() {
        return this.metaInfo;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Integer getStaticForm() {
        return this.staticForm;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final CJRGroupings getGroupings() {
        return this.groupings;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getMetaTitle() {
        return this.metaTitle;
    }

    public final List<GroupAttributesItem> component34() {
        return this.attributes;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getGaKey() {
        return this.gaKey;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getMetaKeyword() {
        return this.metaKeyword;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final CJRExtensionAttributes getExtnAttrs() {
        return this.extnAttrs;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final CJRCategoryData getNextLevelGroupingData() {
        return this.nextLevelGroupingData;
    }

    public final Map<String, CJRSelectedGroupItem> component39() {
        return this.selectedGroupItemHashMap;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getGroupingCollapsible() {
        return this.groupingCollapsible;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final int getGroupLevel() {
        return this.groupLevel;
    }

    public final List<CJRInputFieldsItem> component42() {
        return this.inputFields;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final int getCachedLangId() {
        return this.cachedLangId;
    }

    public final List<Object> component5() {
        return this.applicableCities;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    public final List<CJRRelatedCategory> component7() {
        return this.relatedCategories;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDisclaimerHtml() {
        return this.disclaimerHtml;
    }

    public final CJRCategoryData copy(List<? extends Object> bottomStripUtilities, Integer showFastForward, Integer showUpgrade, Integer groupingCollapsible, List<? extends Object> applicableCities, String displayName, List<CJRRelatedCategory> relatedCategories, String description, String disclaimerHtml, String metaDescription, String fastForwardText, String disclaimerFastForward, CJRProtectionUrl protectionUrl, Object alert, Integer showHelp, CJRUtilityButtonObjectV4 buttonObject, Integer recentsPrefill, Integer skipDeals, String disclaimer, TopLevelCategoryHeader topLevelCategoryHeader, String extraDescription, String categoryHeader, String canonicalUrl, Long categoryId, List<List<CJRAggrAttrsItem>> aggrAttrs, Integer dealsFastForward, String message, Object logoUrl, String verticalId, CJRMetaInfo metaInfo, Integer staticForm, CJRGroupings groupings, String metaTitle, List<GroupAttributesItem> attributes, String gaKey, String metaKeyword, CJRExtensionAttributes extnAttrs, CJRCategoryData nextLevelGroupingData, Map<String, CJRSelectedGroupItem> selectedGroupItemHashMap, int statusCode, int groupLevel, List<CJRInputFieldsItem> inputFields, int _productListInLastGrouping, int cachedLangId) {
        Intrinsics.checkNotNullParameter(selectedGroupItemHashMap, "selectedGroupItemHashMap");
        return new CJRCategoryData(bottomStripUtilities, showFastForward, showUpgrade, groupingCollapsible, applicableCities, displayName, relatedCategories, description, disclaimerHtml, metaDescription, fastForwardText, disclaimerFastForward, protectionUrl, alert, showHelp, buttonObject, recentsPrefill, skipDeals, disclaimer, topLevelCategoryHeader, extraDescription, categoryHeader, canonicalUrl, categoryId, aggrAttrs, dealsFastForward, message, logoUrl, verticalId, metaInfo, staticForm, groupings, metaTitle, attributes, gaKey, metaKeyword, extnAttrs, nextLevelGroupingData, selectedGroupItemHashMap, statusCode, groupLevel, inputFields, _productListInLastGrouping, cachedLangId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRCategoryData)) {
            return false;
        }
        CJRCategoryData cJRCategoryData = (CJRCategoryData) other;
        return Intrinsics.areEqual(this.bottomStripUtilities, cJRCategoryData.bottomStripUtilities) && Intrinsics.areEqual(this.showFastForward, cJRCategoryData.showFastForward) && Intrinsics.areEqual(this.showUpgrade, cJRCategoryData.showUpgrade) && Intrinsics.areEqual(this.groupingCollapsible, cJRCategoryData.groupingCollapsible) && Intrinsics.areEqual(this.applicableCities, cJRCategoryData.applicableCities) && Intrinsics.areEqual(this.displayName, cJRCategoryData.displayName) && Intrinsics.areEqual(this.relatedCategories, cJRCategoryData.relatedCategories) && Intrinsics.areEqual(this.description, cJRCategoryData.description) && Intrinsics.areEqual(this.disclaimerHtml, cJRCategoryData.disclaimerHtml) && Intrinsics.areEqual(this.metaDescription, cJRCategoryData.metaDescription) && Intrinsics.areEqual(this.fastForwardText, cJRCategoryData.fastForwardText) && Intrinsics.areEqual(this.disclaimerFastForward, cJRCategoryData.disclaimerFastForward) && Intrinsics.areEqual(this.protectionUrl, cJRCategoryData.protectionUrl) && Intrinsics.areEqual(this.alert, cJRCategoryData.alert) && Intrinsics.areEqual(this.showHelp, cJRCategoryData.showHelp) && Intrinsics.areEqual(this.buttonObject, cJRCategoryData.buttonObject) && Intrinsics.areEqual(this.recentsPrefill, cJRCategoryData.recentsPrefill) && Intrinsics.areEqual(this.skipDeals, cJRCategoryData.skipDeals) && Intrinsics.areEqual(this.disclaimer, cJRCategoryData.disclaimer) && Intrinsics.areEqual(this.topLevelCategoryHeader, cJRCategoryData.topLevelCategoryHeader) && Intrinsics.areEqual(this.extraDescription, cJRCategoryData.extraDescription) && Intrinsics.areEqual(this.categoryHeader, cJRCategoryData.categoryHeader) && Intrinsics.areEqual(this.canonicalUrl, cJRCategoryData.canonicalUrl) && Intrinsics.areEqual(this.categoryId, cJRCategoryData.categoryId) && Intrinsics.areEqual(this.aggrAttrs, cJRCategoryData.aggrAttrs) && Intrinsics.areEqual(this.dealsFastForward, cJRCategoryData.dealsFastForward) && Intrinsics.areEqual(this.message, cJRCategoryData.message) && Intrinsics.areEqual(this.logoUrl, cJRCategoryData.logoUrl) && Intrinsics.areEqual(this.verticalId, cJRCategoryData.verticalId) && Intrinsics.areEqual(this.metaInfo, cJRCategoryData.metaInfo) && Intrinsics.areEqual(this.staticForm, cJRCategoryData.staticForm) && Intrinsics.areEqual(this.groupings, cJRCategoryData.groupings) && Intrinsics.areEqual(this.metaTitle, cJRCategoryData.metaTitle) && Intrinsics.areEqual(this.attributes, cJRCategoryData.attributes) && Intrinsics.areEqual(this.gaKey, cJRCategoryData.gaKey) && Intrinsics.areEqual(this.metaKeyword, cJRCategoryData.metaKeyword) && Intrinsics.areEqual(this.extnAttrs, cJRCategoryData.extnAttrs) && Intrinsics.areEqual(this.nextLevelGroupingData, cJRCategoryData.nextLevelGroupingData) && Intrinsics.areEqual(this.selectedGroupItemHashMap, cJRCategoryData.selectedGroupItemHashMap) && this.statusCode == cJRCategoryData.statusCode && this.groupLevel == cJRCategoryData.groupLevel && Intrinsics.areEqual(this.inputFields, cJRCategoryData.inputFields) && this._productListInLastGrouping == cJRCategoryData._productListInLastGrouping && this.cachedLangId == cJRCategoryData.cachedLangId;
    }

    public final List<List<CJRAggrAttrsItem>> getAggrAttrs() {
        return this.aggrAttrs;
    }

    public final Object getAlert() {
        return this.alert;
    }

    public final List<Object> getApplicableCities() {
        return this.applicableCities;
    }

    public final List<GroupAttributesItem> getAttributes() {
        return this.attributes;
    }

    public final List<Object> getBottomStripUtilities() {
        return this.bottomStripUtilities;
    }

    public final CJRUtilityButtonObjectV4 getButtonObject() {
        return this.buttonObject;
    }

    public final int getCachedLangId() {
        return this.cachedLangId;
    }

    public final String getCanonicalUrl() {
        return this.canonicalUrl;
    }

    public final String getCategoryHeader() {
        return this.categoryHeader;
    }

    public final Long getCategoryId() {
        return this.categoryId;
    }

    public final Integer getDealsFastForward() {
        return this.dealsFastForward;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public final String getDisclaimerFastForward() {
        return this.disclaimerFastForward;
    }

    public final String getDisclaimerHtml() {
        return this.disclaimerHtml;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final CJRExtensionAttributes getExtnAttrs() {
        return this.extnAttrs;
    }

    public final String getExtraDescription() {
        return this.extraDescription;
    }

    public final String getFastForwardText() {
        return this.fastForwardText;
    }

    public final JSONArray getFilterJSON() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (CJRSelectedGroupItem cJRSelectedGroupItem : this.selectedGroupItemHashMap.values()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", cJRSelectedGroupItem.getGroupName());
            jSONObject.put("value", cJRSelectedGroupItem.getValue());
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public final String getGAEventCategory() {
        return this.gaKey;
    }

    public final String getGAEventScreenName() {
        return "/" + this.gaKey;
    }

    public final String getGaKey() {
        return this.gaKey;
    }

    public final GroupAttributesItem getGroupFieldV2(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        List<GroupAttributesItem> list = this.attributes;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            GroupAttributesItem groupAttributesItem = (GroupAttributesItem) obj2;
            if (StringsKt.equals$default(groupAttributesItem != null ? groupAttributesItem.getName() : null, groupName, false, 2, null)) {
                obj = obj2;
                break;
            }
        }
        return (GroupAttributesItem) obj;
    }

    public final String getGroupInputFieldValuesForGA() {
        String value = "";
        for (CJRSelectedGroupItem cJRSelectedGroupItem : this.selectedGroupItemHashMap.values()) {
            value = Intrinsics.areEqual(value, "") ? cJRSelectedGroupItem.getValue() : ((Object) value) + "/" + cJRSelectedGroupItem.getValue();
        }
        return value;
    }

    public final int getGroupLevel() {
        return this.groupLevel;
    }

    public final Integer getGroupingCollapsible() {
        return this.groupingCollapsible;
    }

    public final CJRAggsItem getGroupingItem(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        CJRGroupings cJRGroupings = this.groupings;
        if (cJRGroupings != null && !this.selectedGroupItemHashMap.isEmpty() && this.selectedGroupItemHashMap.get(cJRGroupings.getAggKey()) != null) {
            CJRSelectedGroupItem cJRSelectedGroupItem = this.selectedGroupItemHashMap.get(this.groupings.getAggKey());
            CJRAggsItem selectedAggsItem = getSelectedAggsItem(cJRSelectedGroupItem != null ? cJRSelectedGroupItem.getValue() : null, this.groupings.getAggs());
            while (selectedAggsItem != null) {
                if (StringsKt.equals(groupName, selectedAggsItem.getAggKey(), true)) {
                    return selectedAggsItem;
                }
                if (selectedAggsItem.getAggKey() == null || this.selectedGroupItemHashMap.get(selectedAggsItem.getAggKey()) == null) {
                    break;
                }
                CJRSelectedGroupItem cJRSelectedGroupItem2 = this.selectedGroupItemHashMap.get(selectedAggsItem.getAggKey());
                selectedAggsItem = getSelectedAggsItem(cJRSelectedGroupItem2 != null ? cJRSelectedGroupItem2.getValue() : null, selectedAggsItem.getAggs());
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0104 A[EDGE_INSN: B:105:0x0104->B:66:0x0104 BREAK  A[LOOP:2: B:52:0x00d7->B:109:0x00d7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0102 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7 A[LOOP:2: B:52:0x00d7->B:109:0x00d7, LOOP_START, PHI: r0
  0x00d7: PHI (r0v14 net.one97.paytm.recharge.model.v4.CJRAggsItem) = (r0v13 net.one97.paytm.recharge.model.v4.CJRAggsItem), (r0v20 net.one97.paytm.recharge.model.v4.CJRAggsItem) binds: [B:51:0x00d5, B:109:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:67:0x0106  */
    /* JADX WARN: Code duplicated, block: B:68:0x010b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0114  */
    /* JADX WARN: Code duplicated, block: B:74:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x011a  */
    /* JADX WARN: Code duplicated, block: B:77:0x011e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0123  */
    /* JADX WARN: Code duplicated, block: B:83:0x0130  */
    /* JADX WARN: Code duplicated, block: B:84:0x0135  */
    /* JADX WARN: Code duplicated, block: B:87:0x013e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0143  */
    /* JADX WARN: Code duplicated, block: B:90:0x0146  */
    /* JADX WARN: Code duplicated, block: B:91:0x014b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0046 A[ADDED_TO_REGION, EDGE_INSN: B:95:0x0046->B:17:0x0046 BREAK  A[LOOP:0: B:18:0x0047->B:31:0x006d], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x012c A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0046 -> B:18:0x0047). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:52:0x00d7
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.util.List<net.one97.paytm.recharge.model.v4.CJRAggsItem> getGroupingItemList(java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.recharge.model.v4.CJRCategoryData.getGroupingItemList(java.lang.String):java.util.List");
    }

    public final CJRGroupings getGroupings() {
        return this.groupings;
    }

    public final List<CJRInputFieldsItem> getInputFields() {
        return this.inputFields;
    }

    public final CJRCategoryData getLastGroupingData() {
        CJRCategoryData cJRCategoryData = this.nextLevelGroupingData;
        if (cJRCategoryData == null) {
            return this;
        }
        if (cJRCategoryData != null) {
            return cJRCategoryData.getLastGroupingData();
        }
        return null;
    }

    public final Object getLogoUrl() {
        return this.logoUrl;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMetaDescription() {
        return this.metaDescription;
    }

    public final CJRMetaInfo getMetaInfo() {
        return this.metaInfo;
    }

    public final String getMetaKeyword() {
        return this.metaKeyword;
    }

    public final String getMetaTitle() {
        return this.metaTitle;
    }

    public final CJRNextGroupData getNextGroupItemData() {
        CJRAggsItem cJRAggsItem;
        CJRGroupings cJRGroupings = this.groupings;
        if (cJRGroupings != null) {
            List<CJRAggsItem> aggs = cJRGroupings.getAggs();
            CJRAggsItem cJRAggsItem2 = (aggs == null || aggs.isEmpty() || !StringsKt.equals$default(cJRGroupings.getAggs().get(0).getValue(), "N/A", false, 2, null)) ? null : cJRGroupings.getAggs().get(0);
            while (true) {
                cJRAggsItem = cJRAggsItem2;
                List<CJRAggsItem> aggs2 = cJRAggsItem != null ? cJRAggsItem.getAggs() : null;
                if (aggs2 != null && !aggs2.isEmpty()) {
                    Intrinsics.checkNotNull(cJRAggsItem2);
                    List<CJRAggsItem> aggs3 = cJRAggsItem.getAggs();
                    Intrinsics.checkNotNull(aggs3);
                    if (!StringsKt.equals$default(aggs3.get(0).getValue(), "N/A", false, 2, null)) {
                        break;
                    }
                    List<CJRAggsItem> aggs4 = cJRAggsItem.getAggs();
                    Intrinsics.checkNotNull(aggs4);
                    cJRAggsItem2 = aggs4.get(0);
                } else {
                    break;
                }
            }
            String aggKey = cJRGroupings.getAggKey();
            if (cJRAggsItem != null) {
                aggKey = cJRAggsItem.getAggKey();
            }
            if (this.selectedGroupItemHashMap.get(aggKey) == null) {
                return getNextValidGroupItemData();
            }
            CJRSelectedGroupItem cJRSelectedGroupItem = this.selectedGroupItemHashMap.get(this.groupings.getAggKey());
            CJRAggsItem selectedAggsItem = getSelectedAggsItem(cJRSelectedGroupItem != null ? cJRSelectedGroupItem.getValue() : null, this.groupings.getAggs());
            if (cJRAggsItem != null) {
                CJRSelectedGroupItem cJRSelectedGroupItem2 = this.selectedGroupItemHashMap.get(cJRAggsItem.getAggKey());
                selectedAggsItem = getSelectedAggsItem(cJRSelectedGroupItem2 != null ? cJRSelectedGroupItem2.getValue() : null, cJRAggsItem.getAggs());
            }
            while (selectedAggsItem != null) {
                while (selectedAggsItem != null) {
                    CJRAggsItem cJRAggsItem3 = selectedAggsItem;
                    List<CJRAggsItem> aggs5 = cJRAggsItem3.getAggs();
                    if (aggs5 != null && !aggs5.isEmpty()) {
                        List<CJRAggsItem> aggs6 = cJRAggsItem3.getAggs();
                        Intrinsics.checkNotNull(aggs6);
                        if (!StringsKt.equals$default(aggs6.get(0).getValue(), "N/A", false, 2, null)) {
                            break;
                        }
                        List<CJRAggsItem> aggs7 = cJRAggsItem3.getAggs();
                        Intrinsics.checkNotNull(aggs7);
                        selectedAggsItem = aggs7.get(0);
                    } else {
                        break;
                    }
                }
                CJRAggsItem cJRAggsItem4 = selectedAggsItem;
                if (this.selectedGroupItemHashMap.get(cJRAggsItem4 != null ? cJRAggsItem4.getAggKey() : null) == null) {
                    return getNextValidGroupItemData(cJRAggsItem4);
                }
                CJRSelectedGroupItem cJRSelectedGroupItem3 = this.selectedGroupItemHashMap.get(cJRAggsItem4 != null ? cJRAggsItem4.getAggKey() : null);
                selectedAggsItem = getSelectedAggsItem(cJRSelectedGroupItem3 != null ? cJRSelectedGroupItem3.getValue() : null, cJRAggsItem4 != null ? cJRAggsItem4.getAggs() : null);
            }
        }
        return null;
    }

    public final JSONArray getNextGroupingJSONArray() {
        List<List<CJRAggrAttrsItem>> list;
        String value;
        List<GroupAttributesItem> list2 = this.attributes;
        if (list2 != null && list2.size() > 0 && (list = this.aggrAttrs) != null) {
            Intrinsics.checkNotNull(list);
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                List<List<CJRAggrAttrsItem>> list3 = this.aggrAttrs;
                Intrinsics.checkNotNull(list3);
                List<CJRAggrAttrsItem> list4 = list3.get(i10);
                if (list4 != null) {
                    for (CJRAggrAttrsItem cJRAggrAttrsItem : list4) {
                        if (cJRAggrAttrsItem != null && (value = cJRAggrAttrsItem.getValue()) != null) {
                            GroupAttributesItem groupAttributesItem = this.attributes.get(0);
                            if (value.equals(groupAttributesItem != null ? groupAttributesItem.getName() : null)) {
                                JSONArray jSONArray = new JSONArray();
                                List<List<CJRAggrAttrsItem>> list5 = this.aggrAttrs;
                                Intrinsics.checkNotNull(list5);
                                List<CJRAggrAttrsItem> list6 = list5.get(i10 + 1);
                                if (list6 != null) {
                                    for (CJRAggrAttrsItem cJRAggrAttrsItem2 : list6) {
                                        jSONArray.put(cJRAggrAttrsItem2 != null ? cJRAggrAttrsItem2.getValue() : null);
                                    }
                                }
                                return jSONArray;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final CJRCategoryData getNextLevelGroupingData() {
        return this.nextLevelGroupingData;
    }

    public final CJRProtectionUrl getProtectionUrl() {
        return this.protectionUrl;
    }

    public final Integer getRecentsPrefill() {
        return this.recentsPrefill;
    }

    public final List<CJRRelatedCategory> getRelatedCategories() {
        return this.relatedCategories;
    }

    public final CJRSelectedGroupItem getSelectedGroupItem(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        return this.selectedGroupItemHashMap.get(groupName);
    }

    public final Map<String, CJRSelectedGroupItem> getSelectedGroupItemHashMap() {
        return this.selectedGroupItemHashMap;
    }

    public final String getSelectedItemsParams() {
        String str = "";
        for (CJRSelectedGroupItem cJRSelectedGroupItem : this.selectedGroupItemHashMap.values()) {
            str = ((Object) str) + "&" + cJRSelectedGroupItem.getGroupName() + SFMiYa.EQUAL_TO + cJRSelectedGroupItem.getValue();
        }
        return str;
    }

    public final Integer getShowHelp() {
        return this.showHelp;
    }

    public final Integer getShowUpgrade() {
        return this.showUpgrade;
    }

    public final Integer getSkipDeals() {
        return this.skipDeals;
    }

    public final Integer getStaticForm() {
        return this.staticForm;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final TopLevelCategoryHeader getTopLevelCategoryHeader() {
        return this.topLevelCategoryHeader;
    }

    public final String getURLQueryParams() throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        for (CJRSelectedGroupItem cJRSelectedGroupItem : this.selectedGroupItemHashMap.values()) {
            sb2.append("&" + URLEncoder.encode(cJRSelectedGroupItem.getGroupName(), "UTF-8"));
            sb2.append(SFMiYa.EQUAL_TO + URLEncoder.encode(cJRSelectedGroupItem.getValue(), "UTF-8"));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String getVerticalId() {
        return this.verticalId;
    }

    public int hashCode() {
        List<Object> list = this.bottomStripUtilities;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.showFastForward;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.showUpgrade;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.groupingCollapsible;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<Object> list2 = this.applicableCities;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.displayName;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        List<CJRRelatedCategory> list3 = this.relatedCategories;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.disclaimerHtml;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.metaDescription;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.fastForwardText;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.disclaimerFastForward;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        CJRProtectionUrl cJRProtectionUrl = this.protectionUrl;
        int iHashCode13 = (iHashCode12 + (cJRProtectionUrl == null ? 0 : cJRProtectionUrl.hashCode())) * 31;
        Object obj = this.alert;
        int iHashCode14 = (iHashCode13 + (obj == null ? 0 : obj.hashCode())) * 31;
        Integer num4 = this.showHelp;
        int iHashCode15 = (iHashCode14 + (num4 == null ? 0 : num4.hashCode())) * 31;
        CJRUtilityButtonObjectV4 cJRUtilityButtonObjectV4 = this.buttonObject;
        int iHashCode16 = (iHashCode15 + (cJRUtilityButtonObjectV4 == null ? 0 : cJRUtilityButtonObjectV4.hashCode())) * 31;
        Integer num5 = this.recentsPrefill;
        int iHashCode17 = (iHashCode16 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.skipDeals;
        int iHashCode18 = (iHashCode17 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str7 = this.disclaimer;
        int iHashCode19 = (iHashCode18 + (str7 == null ? 0 : str7.hashCode())) * 31;
        TopLevelCategoryHeader topLevelCategoryHeader = this.topLevelCategoryHeader;
        int iHashCode20 = (iHashCode19 + (topLevelCategoryHeader == null ? 0 : topLevelCategoryHeader.hashCode())) * 31;
        String str8 = this.extraDescription;
        int iHashCode21 = (iHashCode20 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.categoryHeader;
        int iHashCode22 = (iHashCode21 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.canonicalUrl;
        int iHashCode23 = (iHashCode22 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Long l10 = this.categoryId;
        int iHashCode24 = (iHashCode23 + (l10 == null ? 0 : l10.hashCode())) * 31;
        List<List<CJRAggrAttrsItem>> list4 = this.aggrAttrs;
        int iHashCode25 = (iHashCode24 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Integer num7 = this.dealsFastForward;
        int iHashCode26 = (iHashCode25 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str11 = this.message;
        int iHashCode27 = (iHashCode26 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Object obj2 = this.logoUrl;
        int iHashCode28 = (iHashCode27 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        String str12 = this.verticalId;
        int iHashCode29 = (iHashCode28 + (str12 == null ? 0 : str12.hashCode())) * 31;
        CJRMetaInfo cJRMetaInfo = this.metaInfo;
        int iHashCode30 = (iHashCode29 + (cJRMetaInfo == null ? 0 : cJRMetaInfo.hashCode())) * 31;
        Integer num8 = this.staticForm;
        int iHashCode31 = (iHashCode30 + (num8 == null ? 0 : num8.hashCode())) * 31;
        CJRGroupings cJRGroupings = this.groupings;
        int iHashCode32 = (iHashCode31 + (cJRGroupings == null ? 0 : cJRGroupings.hashCode())) * 31;
        String str13 = this.metaTitle;
        int iHashCode33 = (iHashCode32 + (str13 == null ? 0 : str13.hashCode())) * 31;
        List<GroupAttributesItem> list5 = this.attributes;
        int iHashCode34 = (iHashCode33 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str14 = this.gaKey;
        int iHashCode35 = (iHashCode34 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.metaKeyword;
        int iHashCode36 = (iHashCode35 + (str15 == null ? 0 : str15.hashCode())) * 31;
        CJRExtensionAttributes cJRExtensionAttributes = this.extnAttrs;
        int iHashCode37 = (iHashCode36 + (cJRExtensionAttributes == null ? 0 : cJRExtensionAttributes.hashCode())) * 31;
        CJRCategoryData cJRCategoryData = this.nextLevelGroupingData;
        int iHashCode38 = (((((((iHashCode37 + (cJRCategoryData == null ? 0 : cJRCategoryData.hashCode())) * 31) + this.selectedGroupItemHashMap.hashCode()) * 31) + Integer.hashCode(this.statusCode)) * 31) + Integer.hashCode(this.groupLevel)) * 31;
        List<CJRInputFieldsItem> list6 = this.inputFields;
        return ((((iHashCode38 + (list6 != null ? list6.hashCode() : 0)) * 31) + Integer.hashCode(this._productListInLastGrouping)) * 31) + Integer.hashCode(this.cachedLangId);
    }

    public final boolean isGroupAPICallRequired() {
        int size;
        List<List<CJRAggrAttrsItem>> list;
        int i10;
        List<CJRAggrAttrsItem> list2;
        List<CJRAggrAttrsItem> list3;
        CJRAggrAttrsItem cJRAggrAttrsItem;
        List<List<CJRAggrAttrsItem>> list4 = this.aggrAttrs;
        if (list4 != null && (size = list4.size()) > 0 && (list = this.aggrAttrs) != null && (list2 = list.get((i10 = size - 1))) != null && list2.size() > 0) {
            List<List<CJRAggrAttrsItem>> list5 = this.aggrAttrs;
            if (getGroupAttributesItemWithName((list5 == null || (list3 = list5.get(i10)) == null || (cJRAggrAttrsItem = list3.get(0)) == null) ? null : cJRAggrAttrsItem.getValue()) == null) {
                return true;
            }
        }
        return false;
    }

    public final boolean isGroupPresentInCategory(String groupName) {
        List<List<CJRAggrAttrsItem>> list;
        if (groupName == null || StringsKt.isBlank(groupName) || (list = this.aggrAttrs) == null) {
            return false;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            List<CJRAggrAttrsItem> list2 = (List) it2.next();
            if (list2 != null) {
                for (CJRAggrAttrsItem cJRAggrAttrsItem : list2) {
                    if (StringsKt.equals(cJRAggrAttrsItem != null ? cJRAggrAttrsItem.getValue() : null, groupName, true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean isPreFillFirstRecentEnabled() {
        CJRExtensionAttributes cJRExtensionAttributes = this.extnAttrs;
        return cJRExtensionAttributes != null && cJRExtensionAttributes.isPreFillFirstRecentEnabled();
    }

    public final boolean isProductListInLastGrouping() {
        return this._productListInLastGrouping == 1;
    }

    public final boolean isRecentsPreFillEnabled() {
        Integer num = this.recentsPrefill;
        return num != null && num.intValue() == 1;
    }

    public final void removeAllSelections() {
        this.nextLevelGroupingData = null;
        this.selectedGroupItemHashMap.clear();
    }

    public final void removeItemFromSelectedHashMap(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        List<List<CJRAggrAttrsItem>> list = this.aggrAttrs;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                List<CJRAggrAttrsItem> list2 = (List) it2.next();
                boolean z10 = false;
                if (list2 != null) {
                    for (CJRAggrAttrsItem cJRAggrAttrsItem : list2) {
                        if (!z10) {
                            if (StringsKt.equals(groupName, cJRAggrAttrsItem != null ? cJRAggrAttrsItem.getValue() : null, true)) {
                                z10 = true;
                            }
                        }
                        if (z10) {
                            this.selectedGroupItemHashMap.remove(cJRAggrAttrsItem != null ? cJRAggrAttrsItem.getValue() : null);
                        }
                    }
                }
                if (z10) {
                    return;
                }
            }
        }
    }

    public final void setAggrAttrs(List<List<CJRAggrAttrsItem>> list) {
        this.aggrAttrs = list;
    }

    public final void setCachedLangId(int i10) {
        this.cachedLangId = i10;
    }

    public final void setCategoryId(Long l10) {
        this.categoryId = l10;
    }

    public final void setGroupLevel(int i10) {
        this.groupLevel = i10;
    }

    public final void setNextGroupingData(CJRCategoryData nextLevelGroupingData) {
        Intrinsics.checkNotNullParameter(nextLevelGroupingData, "nextLevelGroupingData");
        this.nextLevelGroupingData = nextLevelGroupingData;
        if (nextLevelGroupingData != null) {
            nextLevelGroupingData.groupLevel = this.groupLevel + 1;
        }
        if (nextLevelGroupingData != null) {
            nextLevelGroupingData.aggrAttrs = this.aggrAttrs;
        }
    }

    public final void setNextLevelGroupingData(CJRCategoryData cJRCategoryData) {
        this.nextLevelGroupingData = cJRCategoryData;
    }

    public final void setSelectedGroupItemHashMap(Map<String, CJRSelectedGroupItem> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.selectedGroupItemHashMap = map;
    }

    public final void setStatusCode(int i10) {
        this.statusCode = i10;
    }

    public final boolean showFastForward() {
        Integer num = this.showFastForward;
        return num != null && num.intValue() == 1;
    }

    public String toString() {
        return "";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CJRCategoryData(List list, Integer num, Integer num2, Integer num3, List list2, String str, List list3, String str2, String str3, String str4, String str5, String str6, CJRProtectionUrl cJRProtectionUrl, Object obj, Integer num4, CJRUtilityButtonObjectV4 cJRUtilityButtonObjectV4, Integer num5, Integer num6, String str7, TopLevelCategoryHeader topLevelCategoryHeader, String str8, String str9, String str10, Long l10, List list4, Integer num7, String str11, Object obj2, String str12, CJRMetaInfo cJRMetaInfo, Integer num8, CJRGroupings cJRGroupings, String str13, List list5, String str14, String str15, CJRExtensionAttributes cJRExtensionAttributes, CJRCategoryData cJRCategoryData, Map map, int i10, int i11, List list6, int i12, int i13, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        List list7 = (i14 & 1) != 0 ? null : list;
        this(list7, (i14 & 2) != 0 ? null : num, (i14 & 4) != 0 ? null : num2, (i14 & 8) != 0 ? null : num3, (i14 & 16) != 0 ? null : list2, (i14 & 32) != 0 ? null : str, (i14 & 64) != 0 ? null : list3, (i14 & 128) != 0 ? null : str2, (i14 & 256) != 0 ? null : str3, (i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str4, (i14 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str5, (i14 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str6, (i14 & 4096) != 0 ? null : cJRProtectionUrl, (i14 & 8192) != 0 ? null : obj, (i14 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? 0 : num4, (i14 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : cJRUtilityButtonObjectV4, (i14 & 65536) != 0 ? null : num5, (i14 & 131072) != 0 ? null : num6, (i14 & 262144) != 0 ? null : str7, (i14 & 524288) != 0 ? null : topLevelCategoryHeader, (i14 & 1048576) != 0 ? null : str8, (i14 & 2097152) != 0 ? null : str9, (i14 & 4194304) != 0 ? null : str10, (i14 & 8388608) != 0 ? null : l10, (i14 & 16777216) != 0 ? null : list4, (i14 & 33554432) != 0 ? null : num7, (i14 & 67108864) != 0 ? null : str11, (i14 & 134217728) != 0 ? null : obj2, (i14 & 268435456) != 0 ? null : str12, (i14 & 536870912) != 0 ? null : cJRMetaInfo, (i14 & 1073741824) != 0 ? null : num8, (i14 & Integer.MIN_VALUE) != 0 ? null : cJRGroupings, (i15 & 1) != 0 ? null : str13, (i15 & 2) != 0 ? null : list5, (i15 & 4) != 0 ? null : str14, (i15 & 8) != 0 ? null : str15, (i15 & 16) != 0 ? null : cJRExtensionAttributes, (i15 & 32) != 0 ? null : cJRCategoryData, (i15 & 64) != 0 ? new HashMap() : map, (i15 & 128) != 0 ? 0 : i10, (i15 & 256) != 0 ? 0 : i11, (i15 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : list6, (i15 & RedirectTrail.MAX_SERIALIZED_LEN) == 0 ? i12 : 0, (i15 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? -1 : i13);
    }

    /* JADX INFO: renamed from: getDealsFastForward, reason: collision with other method in class */
    public final boolean m1991getDealsFastForward() {
        Integer num = this.dealsFastForward;
        return num != null && num.intValue() == 1;
    }

    public CJRCategoryData(List<? extends Object> list, Integer num, Integer num2, Integer num3, List<? extends Object> list2, String str, List<CJRRelatedCategory> list3, String str2, String str3, String str4, String str5, String str6, CJRProtectionUrl cJRProtectionUrl, Object obj, Integer num4, CJRUtilityButtonObjectV4 cJRUtilityButtonObjectV4, Integer num5, Integer num6, String str7, TopLevelCategoryHeader topLevelCategoryHeader, String str8, String str9, String str10, Long l10, List<List<CJRAggrAttrsItem>> list4, Integer num7, String str11, Object obj2, String str12, CJRMetaInfo cJRMetaInfo, Integer num8, CJRGroupings cJRGroupings, String str13, List<GroupAttributesItem> list5, String str14, String str15, CJRExtensionAttributes cJRExtensionAttributes, CJRCategoryData cJRCategoryData, Map<String, CJRSelectedGroupItem> selectedGroupItemHashMap, int i10, int i11, List<CJRInputFieldsItem> list6, int i12, int i13) {
        Intrinsics.checkNotNullParameter(selectedGroupItemHashMap, "selectedGroupItemHashMap");
        this.bottomStripUtilities = list;
        this.showFastForward = num;
        this.showUpgrade = num2;
        this.groupingCollapsible = num3;
        this.applicableCities = list2;
        this.displayName = str;
        this.relatedCategories = list3;
        this.description = str2;
        this.disclaimerHtml = str3;
        this.metaDescription = str4;
        this.fastForwardText = str5;
        this.disclaimerFastForward = str6;
        this.protectionUrl = cJRProtectionUrl;
        this.alert = obj;
        this.showHelp = num4;
        this.buttonObject = cJRUtilityButtonObjectV4;
        this.recentsPrefill = num5;
        this.skipDeals = num6;
        this.disclaimer = str7;
        this.topLevelCategoryHeader = topLevelCategoryHeader;
        this.extraDescription = str8;
        this.categoryHeader = str9;
        this.canonicalUrl = str10;
        this.categoryId = l10;
        this.aggrAttrs = list4;
        this.dealsFastForward = num7;
        this.message = str11;
        this.logoUrl = obj2;
        this.verticalId = str12;
        this.metaInfo = cJRMetaInfo;
        this.staticForm = num8;
        this.groupings = cJRGroupings;
        this.metaTitle = str13;
        this.attributes = list5;
        this.gaKey = str14;
        this.metaKeyword = str15;
        this.extnAttrs = cJRExtensionAttributes;
        this.nextLevelGroupingData = cJRCategoryData;
        this.selectedGroupItemHashMap = selectedGroupItemHashMap;
        this.statusCode = i10;
        this.groupLevel = i11;
        this.inputFields = list6;
        this._productListInLastGrouping = i12;
        this.cachedLangId = i13;
    }

    private final CJRNextGroupData getNextValidGroupItemData() {
        List<CJRAggsItem> aggs;
        String value;
        CJRGroupings cJRGroupings = this.groupings;
        GroupAttributesItem groupAttributesItemWithName = getGroupAttributesItemWithName(cJRGroupings != null ? cJRGroupings.getAggKey() : null);
        CJRGroupings cJRGroupings2 = this.groupings;
        if (cJRGroupings2 == null || (aggs = cJRGroupings2.getAggs()) == null || Intrinsics.compare(aggs.size(), 0) <= 0 || (value = this.groupings.getAggs().get(0).getValue()) == null) {
            return null;
        }
        if (!value.equals("N/A") && (groupAttributesItemWithName == null || groupAttributesItemWithName.showField())) {
            return new CJRNextGroupData(this.groupLevel, this.groupings.getAggKey(), groupAttributesItemWithName, this.groupings.getAggs());
        }
        return getNextValidGroupItemData(this.groupings.getAggs().get(0));
    }
}

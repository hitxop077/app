package com.paytmbank.walletnew.utilitycommon;

import X7.bmQ.LXsi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.Window;
import android.widget.TextView;
import com.android.volley.Request;
import com.paytm.utility.CustomTypefaceSpan;
import com.paytmbank.networkmodule.PBNetworkVolley;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.AZpXlk8;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.NTSBUX;
import com.paytmbank.walletnew.Qx6rZux1;
import com.paytmbank.walletnew.R19Com;
import com.paytmbank.walletnew.T7aDR;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.Wgo6ZTRg;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLDecoder;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.CJRSubWallet;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import p497q7.IJQvNt;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ!\u0010\f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0016\u0010\u001d\u001a\u0012\u0012\f\u0012\n\u0018\u00010\u001bj\u0004\u0018\u0001`\u001c\u0018\u00010\u001a¢\u0006\u0004\b\u0018\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010!J\u001d\u0010#\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b#\u0010!J\u0017\u0010%\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b%\u0010\u0010J\u0017\u0010'\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b'\u0010\u0010J\u0017\u0010)\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b)\u0010\u0010J\u0017\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b.\u0010,J!\u00100\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b0\u00101J!\u00102\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b2\u00101J\u0017\u00104\u001a\u0004\u0018\u00010\u00062\u0006\u00103\u001a\u00020\u0006¢\u0006\u0004\b4\u0010,J\u0017\u00105\u001a\u0004\u0018\u00010\u00062\u0006\u00103\u001a\u00020\u0006¢\u0006\u0004\b5\u0010,J'\u00109\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u00106\u001a\u00020\u00062\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b=\u0010<J\u0017\u0010>\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b@\u0010?J\u0019\u0010A\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bC\u0010BJ\u0019\u0010D\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bD\u0010BJ\u0019\u0010E\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bE\u0010BJ\u001f\u0010J\u001a\u0004\u0018\u00010I2\u000e\u0010H\u001a\n\u0018\u00010Fj\u0004\u0018\u0001`G¢\u0006\u0004\bJ\u0010KJ\u001d\u0010M\u001a\u00020I2\u000e\u0010H\u001a\n\u0018\u00010Fj\u0004\u0018\u0001`L¢\u0006\u0004\bM\u0010NJ!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010I¢\u0006\u0004\b\t\u0010OJ\u001f\u0010\f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020I¢\u0006\u0004\b\f\u0010PJ\u001f\u0010R\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010Q\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bR\u0010\nJ\u0017\u0010S\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bS\u0010BJ!\u0010T\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bT\u0010\nJ\u001f\u0010U\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\bU\u0010<J\u0017\u0010V\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bV\u0010?J\u001d\u0010Y\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\u0006¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u0004\u0018\u00010[2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\\\u0010]J+\u0010`\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00162\b\u0010^\u001a\u0004\u0018\u00010\u00062\b\u0010_\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b`\u0010aJ5\u0010`\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00162\b\u0010^\u001a\u0004\u0018\u00010\u00062\b\u0010_\u001a\u0004\u0018\u00010\u00062\b\u0010c\u001a\u0004\u0018\u00010b¢\u0006\u0004\b`\u0010dJ\u0015\u0010f\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020\u0006¢\u0006\u0004\bf\u0010\u0010J\u0015\u0010g\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020\u0006¢\u0006\u0004\bg\u0010\u0010J\u0015\u0010h\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020\u0006¢\u0006\u0004\bh\u0010\u0010J%\u0010l\u001a\u00020\u000e2\u0006\u0010i\u001a\u00020\u00062\u0006\u0010j\u001a\u00020I2\u0006\u0010k\u001a\u00020I¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u0004\u0018\u00010\u00062\u0006\u0010n\u001a\u00020\u0006¢\u0006\u0004\bo\u0010,J\u0017\u0010p\u001a\u0004\u0018\u00010\u00062\u0006\u0010n\u001a\u00020\u0006¢\u0006\u0004\bp\u0010,J\u001d\u0010r\u001a\u00020I2\u0006\u0010i\u001a\u00020I2\u0006\u0010q\u001a\u00020I¢\u0006\u0004\br\u0010sJ%\u0010t\u001a\u00020I2\u0006\u0010i\u001a\u00020I2\u0006\u0010q\u001a\u00020I2\u0006\u0010W\u001a\u00020I¢\u0006\u0004\bt\u0010uJ%\u0010x\u001a\u00020I2\u0006\u0010i\u001a\u00020I2\u0006\u0010v\u001a\u00020I2\u0006\u0010w\u001a\u00020I¢\u0006\u0004\bx\u0010uJ\u001d\u0010{\u001a\u00020I2\u0006\u0010\u0007\u001a\u00020I2\u0006\u0010z\u001a\u00020y¢\u0006\u0004\b{\u0010|J\u0015\u0010}\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b}\u0010,J!\u0010\u0081\u0001\u001a\u00020\b2\u0006\u0010~\u001a\u00020\u00042\u0007\u0010\u0080\u0001\u001a\u00020\u007f¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J \u0010T\u001a\u00020\b2\b\u0010~\u001a\u0004\u0018\u00010\u00042\u0007\u0010\u0083\u0001\u001a\u00020I¢\u0006\u0004\bT\u0010PJ\"\u0010\u0085\u0001\u001a\u00020\b2\b\u0010~\u001a\u0004\u0018\u00010\u00042\u0007\u0010\u0084\u0001\u001a\u00020I¢\u0006\u0005\b\u0085\u0001\u0010PJ\u0019\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0005\b\u0086\u0001\u0010,J!\u0010\u0088\u0001\u001a\u00020\b2\u0006\u0010i\u001a\u00020\u00062\u0007\u0010\u0087\u0001\u001a\u000207¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J!\u0010\u008a\u0001\u001a\u00020\b2\u0006\u0010i\u001a\u00020\u00062\u0007\u0010\u0087\u0001\u001a\u000207¢\u0006\u0006\b\u008a\u0001\u0010\u0089\u0001J\"\u0010\u008c\u0001\u001a\u00020\b2\u0007\u0010\u008b\u0001\u001a\u00020\u00062\u0007\u0010\u0087\u0001\u001a\u000207¢\u0006\u0006\b\u008c\u0001\u0010\u0089\u0001J1\u0010\u0090\u0001\u001a\u00020\u00062\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0006¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J1\u0010\u0092\u0001\u001a\u00020\u00062\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0006¢\u0006\u0006\b\u0092\u0001\u0010\u0091\u0001J!\u0010\u0093\u0001\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0005\b\u0093\u0001\u0010\nJ\u0017\u0010\u0094\u0001\u001a\u00020\u000e2\u0006\u0010i\u001a\u00020\u0006¢\u0006\u0005\b\u0094\u0001\u0010\u0010J\u0017\u0010\u0095\u0001\u001a\u00020\u000e2\u0006\u0010i\u001a\u00020\u0006¢\u0006\u0005\b\u0095\u0001\u0010\u0010J\u0019\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010n\u001a\u00020\u0006¢\u0006\u0005\b\u0096\u0001\u0010,J#\u0010\u0098\u0001\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0006¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J.\u0010\u009b\u0001\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0006¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J&\u0010\u009f\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u009e\u00012\u0007\u0010\u009d\u0001\u001a\u00020\u0006¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J1\u0010¤\u0001\u001a\u00020\u00062\t\u0010¡\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010¢\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010£\u0001\u001a\u0004\u0018\u00010\u0006¢\u0006\u0006\b¤\u0001\u0010\u0091\u0001J#\u0010¤\u0001\u001a\u00020\u00062\u0007\u0010¥\u0001\u001a\u00020\u00062\t\u0010£\u0001\u001a\u0004\u0018\u00010\u0006¢\u0006\u0005\b¤\u0001\u0010ZJ-\u0010©\u0001\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0011\u0010¨\u0001\u001a\f\u0018\u00010¦\u0001j\u0005\u0018\u0001`§\u0001¢\u0006\u0006\b©\u0001\u0010ª\u0001J$\u0010©\u0001\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\t\u0010«\u0001\u001a\u0004\u0018\u00010\u0006¢\u0006\u0005\b©\u0001\u0010\nJ\u0019\u0010¬\u0001\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0005\b¬\u0001\u0010?J\u0019\u0010\u00ad\u0001\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0005\b\u00ad\u0001\u0010BJ!\u0010®\u0001\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0005\b®\u0001\u0010<J\u001a\u0010°\u0001\u001a\u00020\u00062\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u0006¢\u0006\u0005\b°\u0001\u0010,J\u0010\u0010±\u0001\u001a\u00020\u000e¢\u0006\u0006\b±\u0001\u0010²\u0001J#\u0010´\u0001\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0007\u0010³\u0001\u001a\u00020\u0006¢\u0006\u0006\b´\u0001\u0010\u0099\u0001J\"\u0010¶\u0001\u001a\u00020\u000e2\u0007\u0010³\u0001\u001a\u00020\u00062\u0007\u0010µ\u0001\u001a\u00020\u0006¢\u0006\u0006\b¶\u0001\u0010·\u0001J#\u0010¹\u0001\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0007\u0010¸\u0001\u001a\u00020\u0006¢\u0006\u0006\b¹\u0001\u0010\u0099\u0001J\"\u0010º\u0001\u001a\u00020\u000e2\u0007\u0010¸\u0001\u001a\u00020\u00062\u0007\u0010µ\u0001\u001a\u00020\u0006¢\u0006\u0006\bº\u0001\u0010·\u0001J\"\u0010»\u0001\u001a\u00020\u000e2\u0007\u0010³\u0001\u001a\u00020\u00062\u0007\u0010µ\u0001\u001a\u00020\u0006¢\u0006\u0006\b»\u0001\u0010·\u0001J\"\u0010¼\u0001\u001a\u00020\u000e2\u0007\u0010¸\u0001\u001a\u00020\u00062\u0007\u0010µ\u0001\u001a\u00020\u0006¢\u0006\u0006\b¼\u0001\u0010·\u0001R\u0014\u0010¿\u0001\u001a\u00020\u00068F¢\u0006\b\u001a\u0006\b½\u0001\u0010¾\u0001¨\u0006À\u0001"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/CJRWalletUtility;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "value", "", "setPrefWalletBalance", "(Landroid/content/Context;Ljava/lang/String;)V", "setPrefWalletGvWalletBalance", "setPrefVoucherBalance", "qrData", "", "parseVCard", "(Ljava/lang/String;)Z", "Landroid/content/Intent;", "data", "Landroid/os/Bundle;", "getP2PBundle", "(Landroid/content/Intent;)Landroid/os/Bundle;", "Landroid/app/Activity;", "activity", "showNetworkErrorAlert", "(Landroid/app/Activity;)V", "Lcom/android/volley/Request;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRDataModel;", "request", "(Landroid/app/Activity;Lcom/android/volley/Request;)V", "inContactNumber", "getMobileNumber", "(Landroid/app/Activity;Ljava/lang/String;)Ljava/lang/String;", "removeSpaceAndBracketP2P", "filterMobileNumberP2P", "mobileNumber", "isValidMobile", SDKConstants.KEY_MERCHANT_ID, "isValidMerchantId", "emailId", "isValidEmail", "dateTime", "getFormattedDateFromMilliSeconds", "(Ljava/lang/String;)Ljava/lang/String;", "number", "formatNumber", HicDZW.KEY_PHONE, "getImageUriFromContacts", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "getNameFromContacts", "name", "getInitials", "getInitialsSingle", "no", "Landroid/widget/TextView;", "accountView", "validateSelectedContact", "(Landroid/app/Activity;Ljava/lang/String;Landroid/widget/TextView;)Z", "setPrefPendingRequestsListUpdateRequired", "(Landroid/content/Context;Z)V", "setPrefYourRequestsListUpdateRequired", "getPrefPendingRequestsListUpdateRequired", "(Landroid/content/Context;)Z", "getPrefYourRequestsListUpdateRequired", "getPrefWalletBalance", "(Landroid/content/Context;)Ljava/lang/String;", "getPrefMainWalletBalance", "getPrefGVAndWalletCombinedBalance", "getPrefVoucherBalance", "Lcom/paytmbank/walletnew/R19Com;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRCashWalletResponse;", "response", "", "getPaytmBalance", "(Lcom/paytmbank/walletnew/R19Com;)Ljava/lang/Double;", "Lcom/paytmbank/walletnew/walletlibalias/BaseCJRCashWalletResponse;", "getAddMoneyAndGvCombineBalance", "(Lcom/paytmbank/walletnew/R19Com;)D", "(Landroid/content/Context;Ljava/lang/Double;)V", "(Landroid/content/Context;D)V", "previousSelection", "setPreviousSelectionInPreferences", "getPreviousSelectionInPreferences", "setPrefMainWalletBalance", "setPrefShowWalletAppAdBanner", "getPrefShowWalletAppAdBanner", UtilsConstants.WALLET_BALANCE, "sendMoneyAmount", "getDifferentialAmount", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/app/Dialog;", "getWalletStyleProgressDialog", "(Landroid/app/Activity;)Landroid/app/Dialog;", "title", "message", "showCustomAlert", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/DialogInterface$OnClickListener;", "positivelictener", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V", "accNumber", "isValidP2BAccountNumber", "isValidP2BAccountNumberForMoneyTransfer", "isValidNumericAccountNumber", "amount", "minAmount", "maxAmount", "isValidP2BAmount", "(Ljava/lang/String;DD)Z", "text", "getFirstValidAccountNumber", "getFirstValidIFSC", "commission", "getP2BTotalAmount", "(DD)D", "getP2BTotalAmountForPPB", "(DDD)D", "fixedCommission", "floatRate", "getP2BCommission", "", "places", "round", "(DI)D", "roundOffString", "appContext", "Lcom/paytmbank/walletnew/Qx6rZux1;", "listener", "forceUpdateBalance", "(Landroid/content/Context;Lcom/paytmbank/walletnew/Qx6rZux1;)V", "paytmWalletBalance", SFConstants.UPI_LITE_BALANCE, "setPrefWalletAndGvBalance", "parseMobikwikNumber", "txt", "updateAmount", "(Ljava/lang/String;Landroid/widget/TextView;)V", "updateAmountForPassbookAnimation", "orderId", "updateOderIdForMerchant", "fromFormat", "toFormat", PaytmDbTables$EventLogColumns.COLUMN_TIME, "dateFormatter", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "dateFormatterUTC", "copyToClipBoard", "isValidAmountForUpi", "isValidAmount", "getFirstValidMobileNumber", "packageName", "isAppInstalled", "(Landroid/content/Context;Ljava/lang/String;)Z", "msg", "socialSharing", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "url", "", "splitQuery", "(Ljava/lang/String;)Ljava/util/Map;", "date", "formatFrom", "formatTo", "convertDateFormat", "strDate", "Lcom/paytmbank/walletnew/NTSBUX;", "Lcom/paytmbank/walletnew/walletlibalias/BaseCJRCashWallet;", "cashWallet", "setWalletGrade", "(Landroid/content/Context;Lcom/paytmbank/walletnew/NTSBUX;)V", SFMiYa.KEY_MIN_KYC_STATUS, "getPrefRefundSetting", "getWalletGrade", "setPrefRefundSetting", "code", "getQRInfoRequestBody", "isAddMoneyDefferedFlowEnabled", "()Z", "minVersion", "isCompatibleWithMinVersion", "appVersion", "isFeatureCompatibleWithMinVersion", "(Ljava/lang/String;Ljava/lang/String;)Z", "maxVersion", "isCompatibleWithMaxVersion", "isFeatureCompatibleWithMaxVersion", "compareMinAndAppVersion", "compareMaxAndAppVersion", "getCurrentTime", "()Ljava/lang/String;", "currentTime", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJRWalletUtility {
    public static final CJRWalletUtility INSTANCE = new CJRWalletUtility();

    private CJRWalletUtility() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit forceUpdateBalance$lambda$20(Context context, Qx6rZux1 qx6rZux1, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        if (pBNetworkDataModel != null && (pBNetworkDataModel instanceof NTSBUX)) {
            NTSBUX ntsbux = (NTSBUX) pBNetworkDataModel;
            R19Com r19ComA = ntsbux.a();
            Intrinsics.checkNotNullExpressionValue(r19ComA, "getResponse(...)");
            if (StringsKt.equals(ntsbux.c(), "SUCCESS", true)) {
                CJRWalletUtility cJRWalletUtility = INSTANCE;
                cJRWalletUtility.setPrefWalletBalance(context, cJRWalletUtility.getPaytmBalance(r19ComA));
                Double dAXYSYCVY = Wgo6ZTRg.eszJ2B0a.aXYSYCVY(r19ComA);
                cJRWalletUtility.setPrefMainWalletBalance(context, dAXYSYCVY != null ? dAXYSYCVY.doubleValue() : 0.0d);
                String strD = r19ComA.d();
                Intrinsics.checkNotNullExpressionValue(strD, "getWalletGrade(...)");
                if (!IJQvNt.aXYSYCVY(strD)) {
                    cJRWalletUtility.setWalletGrade(context, r19ComA.d());
                }
                qx6rZux1.a();
                cJRWalletUtility.setPrefWalletAndGvBalance(context, cJRWalletUtility.getAddMoneyAndGvCombineBalance(r19ComA));
            } else {
                qx6rZux1.a(context.getString(KOcix7AQ.wallet_balance_status), TextUtils.isEmpty(ntsbux.c()) ? context.getString(KOcix7AQ.fallback_message_check_balance) : ntsbux.c());
            }
        } else if (pBNetworkCustomError != null) {
            qx6rZux1.a(context.getString(KOcix7AQ.data_display_error), context.getString(KOcix7AQ.we_faced_an_issue_in_displaying_correct_data));
        }
        return Unit.INSTANCE;
    }

    private final Bundle getP2PBundle(Intent data) {
        Bundle bundle = new Bundle();
        if (data.hasExtra("PHONE_NUMBER")) {
            bundle.putString("PHONE_NUMBER", data.getStringExtra("PHONE_NUMBER"));
        }
        if (data.hasExtra("NAME")) {
            bundle.putString("NAME", data.getStringExtra("NAME"));
        }
        if (data.hasExtra("UPI_ADDRESS")) {
            bundle.putString("UPI_ADDRESS", data.getStringExtra("UPI_ADDRESS"));
        }
        if (data.hasExtra("MODE")) {
            bundle.putString("MODE", data.getStringExtra("MODE"));
        }
        if (data.hasExtra(Ac.RFQ3AA8.GTM_KEY_AMOUNT)) {
            bundle.putString(Ac.RFQ3AA8.GTM_KEY_AMOUNT, data.getStringExtra(Ac.RFQ3AA8.GTM_KEY_AMOUNT));
        }
        if (data.hasExtra("BASE_UPI_RESPONSE")) {
            bundle.putSerializable("BASE_UPI_RESPONSE", data.getSerializableExtra("BASE_UPI_RESPONSE"));
        }
        return bundle;
    }

    private final boolean parseVCard(String qrData) {
        Matcher matcher = Pattern.compile("BEGIN:VCARD", 2).matcher(qrData);
        return matcher.find() && matcher.start() == 0;
    }

    private final void setPrefWalletGvWalletBalance(Context context, String value) {
        if (context != null) {
            AZpXlk8.eszJ2B0a.zPJpxWz(context.getApplicationContext(), AddMoneyConstants.PREF_KEY_WALLET__GV_BALANCE, value, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNetworkErrorAlert$lambda$0(Activity activity, Request request, DialogInterface dialogInterface, int i10) {
        if (Lx1jI.eGN7m5(activity)) {
            PBNetworkVolley.getRequestQueue(activity.getApplicationContext()).add(request);
        } else {
            INSTANCE.showNetworkErrorAlert(activity, request);
        }
    }

    public final boolean compareMaxAndAppVersion(String maxVersion, String appVersion) {
        Intrinsics.checkNotNullParameter(maxVersion, "maxVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        String[] strArr = (String[]) new Regex("\\.").split(appVersion, 0).toArray(new String[0]);
        String[] strArr2 = (String[]) new Regex("\\.").split(maxVersion, 0).toArray(new String[0]);
        int iMax = Math.max(strArr.length, strArr2.length);
        for (int i10 = 0; i10 < iMax; i10++) {
            if (i10 == strArr2.length) {
                return Integer.parseInt(strArr[i10]) <= 0;
            }
            if (i10 == strArr.length) {
                return true;
            }
            if (i10 >= 2) {
                int iPow = Integer.parseInt(strArr2[i10]);
                int iPow2 = Integer.parseInt(strArr[i10]);
                int i11 = 0;
                for (int i12 = iPow; i12 > 0; i12 /= 10) {
                    i11++;
                }
                int i13 = 0;
                for (int i14 = iPow2; i14 > 0; i14 /= 10) {
                    i13++;
                }
                if (i11 > i13) {
                    iPow2 *= (int) Math.pow(10.0d, i11 - i13);
                } else if (i13 > i11) {
                    iPow *= (int) Math.pow(10.0d, i13 - i11);
                }
                if (iPow2 > iPow) {
                    return false;
                }
            } else {
                if (Integer.parseInt(strArr[i10]) > Integer.parseInt(strArr2[i10])) {
                    return false;
                }
                if (Integer.parseInt(strArr[i10]) < Integer.parseInt(strArr2[i10])) {
                    return true;
                }
            }
        }
        return true;
    }

    public final boolean compareMinAndAppVersion(String minVersion, String appVersion) {
        Intrinsics.checkNotNullParameter(minVersion, "minVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        String[] strArr = (String[]) new Regex("\\.").split(appVersion, 0).toArray(new String[0]);
        String[] strArr2 = (String[]) new Regex("\\.").split(minVersion, 0).toArray(new String[0]);
        int length = strArr.length > strArr2.length ? strArr.length : strArr2.length;
        for (int i10 = 0; i10 < length && i10 != strArr2.length; i10++) {
            if (i10 == strArr.length) {
                return Integer.valueOf(strArr2[i10]).intValue() <= 0;
            }
            if (i10 >= 2) {
                Integer numValueOf = Integer.valueOf(strArr2[i10]);
                Integer numValueOf2 = Integer.valueOf(strArr[i10]);
                int i11 = 0;
                for (Integer numValueOf3 = numValueOf; numValueOf3.intValue() > 0; numValueOf3 = Integer.valueOf(numValueOf3.intValue() / 10)) {
                    i11++;
                }
                int i12 = 0;
                for (Integer numValueOf4 = numValueOf2; numValueOf4.intValue() > 0; numValueOf4 = Integer.valueOf(numValueOf4.intValue() / 10)) {
                    i12++;
                }
                if (i11 > i12) {
                    numValueOf2 = Integer.valueOf(numValueOf2.intValue() * ((int) Math.pow(10.0d, i11 - i12)));
                } else if (i12 > i11) {
                    numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) Math.pow(10.0d, i12 - i11)));
                }
                if (numValueOf2.intValue() < numValueOf.intValue()) {
                    return false;
                }
            } else {
                if (Integer.valueOf(strArr[i10]).intValue() < Integer.valueOf(strArr2[i10]).intValue()) {
                    return false;
                }
                if (Integer.valueOf(strArr[i10]).intValue() > Integer.valueOf(strArr2[i10]).intValue()) {
                    return true;
                }
            }
        }
        return true;
    }

    public final String convertDateFormat(String date, String formatFrom, String formatTo) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(formatFrom);
        try {
            String str = new SimpleDateFormat(formatTo).format(simpleDateFormat.parse(date));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (ParseException unused) {
            return "";
        }
    }

    public final void copyToClipBoard(Context context, String qrData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipData clipDataNewPlainText = ClipData.newPlainText("Copied Text", qrData);
        Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
        ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
    }

    public final String dateFormatter(String fromFormat, String toFormat, String time) {
        try {
            return new SimpleDateFormat(toFormat).format(new SimpleDateFormat(fromFormat, Locale.ENGLISH).parse(time));
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public final String dateFormatterUTC(String fromFormat, String toFormat, String time) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(fromFormat, Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
            return new SimpleDateFormat(toFormat).format(simpleDateFormat.parse(time));
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public final String filterMobileNumberP2P(Activity activity, String inContactNumber) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(inContactNumber, "inContactNumber");
        if (TextUtils.isEmpty(inContactNumber)) {
            return "";
        }
        int length = inContactNumber.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) inContactNumber.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String strReplace = new Regex("[^\\d+]").replace(inContactNumber.subSequence(i10, length + 1).toString(), "");
        String string = activity.getString(KOcix7AQ.mobile_number_prefix_91);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i11 = 2;
        if (StringsKt.startsWith$default(strReplace, string, false, 2, (Object) null)) {
            i11 = 3;
        } else {
            String string2 = activity.getString(KOcix7AQ.mobile_number_prefix_91_without_plus);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (!StringsKt.startsWith$default(strReplace, string2, false, 2, (Object) null)) {
                String string3 = activity.getString(KOcix7AQ.mobile_number_prefix_0);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                i11 = StringsKt.startsWith$default(strReplace, string3, false, 2, (Object) null) ? 1 : 0;
            }
        }
        String strSubstring = strReplace.substring(i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int length2 = strSubstring.length() - 1;
        int i12 = 0;
        boolean z12 = false;
        while (i12 <= length2) {
            boolean z13 = Intrinsics.compare((int) strSubstring.charAt(!z12 ? i12 : length2), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length2--;
            } else if (z13) {
                i12++;
            } else {
                z12 = true;
            }
        }
        return new Regex(" ").replace(strSubstring.subSequence(i12, length2 + 1).toString(), "");
    }

    public final void forceUpdateBalance(final Context appContext, final Qx6rZux1 listener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isDetailInfo", "YES");
            T7aDR.eszJ2B0a(appContext, W7Cnq5.f3742b, "updateBalance", new NTSBUX(), jSONObject, new Function2() { // from class: o9.N1vNRFSd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CJRWalletUtility.forceUpdateBalance$lambda$20(appContext, listener, (PBNetworkDataModel) obj, (PBNetworkCustomError) obj2);
                }
            });
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final String formatNumber(String number) {
        if (number != null) {
            try {
                int length = number.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.compare((int) number.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                if (!StringsKt.equals(number.subSequence(i10, length + 1).toString(), "", true)) {
                    String str = new DecimalFormat("##,##,##,##,###.##").format(Float.parseFloat(number));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    return str;
                }
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
            }
        }
        return "";
    }

    public final double getAddMoneyAndGvCombineBalance(R19Com response) {
        List listB = response != null ? response.b() : null;
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<net.one97.paytm.common.entity.wallet.CJRSubWallet>");
        int size = listB.size();
        double balance = 0.0d;
        for (int i10 = 0; i10 < size; i10++) {
            CJRSubWallet cJRSubWallet = (CJRSubWallet) listB.get(i10);
            String subWalletName = cJRSubWallet.getSubWalletName();
            Intrinsics.checkNotNullExpressionValue(subWalletName, pdEt.fkpzSwwLGAwC);
            if (StringsKt.contains$default((CharSequence) "MAIN,GIFT_VOUCHER", (CharSequence) subWalletName, false, 2, (Object) null)) {
                balance += cJRSubWallet.getBalance();
            }
        }
        return balance;
    }

    public final String getCurrentTime() {
        String str = new SimpleDateFormat(SFMiYa.LIFAFA_SENT_SCREEN_DATE_WITH_TIME).format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String getDifferentialAmount(String walletBalance, String sendMoneyAmount) {
        Intrinsics.checkNotNullParameter(walletBalance, "walletBalance");
        Intrinsics.checkNotNullParameter(sendMoneyAmount, "sendMoneyAmount");
        try {
            if (!TextUtils.isEmpty(walletBalance) && !TextUtils.isEmpty(sendMoneyAmount)) {
                double d10 = Double.parseDouble(walletBalance);
                double d11 = Double.parseDouble(sendMoneyAmount);
                if (d10 >= 0.0d) {
                    double d12 = d11 - d10;
                    if (d12 >= 0.0d) {
                        String string = Double.toString(Math.ceil(d12));
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        return string;
                    }
                }
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
        return sendMoneyAmount;
    }

    public final String getFirstValidAccountNumber(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        for (String str : (String[]) StringsKt.split$default((CharSequence) text, new String[]{"\\s|\\n"}, false, 0, 6, (Object) null).toArray(new String[0])) {
            if (isValidNumericAccountNumber(str)) {
                return str;
            }
        }
        return null;
    }

    public final String getFirstValidIFSC(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Pattern patternCompile = Pattern.compile("[A-Za-z]{4}0[A-Z0-9a-z]{6}");
        String[] strArr = (String[]) StringsKt.split$default((CharSequence) text, new String[]{"\\s|\\n"}, false, 0, 6, (Object) null).toArray(new String[0]);
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            try {
                if (str.charAt(4) == 'O' || str.charAt(4) == 'o') {
                    char[] charArray = str.toCharArray();
                    Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                    charArray[4] = '0';
                    str = new String(charArray);
                }
            } catch (Exception unused) {
            }
            if (patternCompile.matcher(str).matches()) {
                return str;
            }
        }
        return null;
    }

    public final String getFirstValidMobileNumber(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        for (String str : (String[]) StringsKt.split$default((CharSequence) text, new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0])) {
            if (Lx1jI.xh7Miikf(str, null, false)) {
                return str;
            }
        }
        return null;
    }

    public final String getFormattedDateFromMilliSeconds(String dateTime) {
        if (dateTime == null) {
            return "";
        }
        try {
            int length = dateTime.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) dateTime.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (dateTime.subSequence(i10, length + 1).toString().length() <= 0) {
                return "";
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SFMiYa.ORDER_SUMMARY_DEFAULT_API_DATE_FORMAT);
            long j10 = Long.parseLong(dateTime);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j10);
            String str = simpleDateFormat.format(calendar.getTime());
            if (TextUtils.isEmpty(str)) {
                return dateTime;
            }
            Intrinsics.checkNotNull(str);
            return StringsKt.replace$default(str, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, " ", false, 4, (Object) null);
        } catch (Exception e10) {
            if (!Lx1jI.jAM6dcNA) {
                return "";
            }
            e10.printStackTrace();
            return "";
        }
    }

    public final String getImageUriFromContacts(Context context, String phone) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (!TextUtils.isEmpty(phone)) {
                Uri uriWithAppendedPath = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(phone));
                ContentResolver contentResolver = context.getContentResolver();
                Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                Cursor cursorQuery = contentResolver.query(uriWithAppendedPath, new String[]{"_id", "photo_thumb_uri"}, null, null, null);
                if (cursorQuery == null) {
                    return null;
                }
                String string = null;
                while (cursorQuery.moveToNext() && (string = cursorQuery.getString(cursorQuery.getColumnIndex("photo_thumb_uri"))) == null) {
                }
                cursorQuery.close();
                return string;
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0042  */
    public final String getInitials(String name) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            if (!TextUtils.isEmpty(name)) {
                String[] strArr = (String[]) StringsKt.split$default((CharSequence) name, new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (strArr == null) {
                    string = null;
                    string2 = null;
                } else if (strArr.length > 1) {
                    string2 = strArr[strArr.length - 1];
                    string = StringsKt.replace$default(name, string2, "", false, 4, (Object) null);
                } else if (strArr.length == 1) {
                    string2 = null;
                    string = name;
                } else {
                    string = null;
                    string2 = null;
                }
                if (!TextUtils.isEmpty(string)) {
                    Intrinsics.checkNotNull(string);
                    int length = string.length() - 1;
                    int i10 = 0;
                    boolean z10 = false;
                    while (i10 <= length) {
                        boolean z11 = Intrinsics.compare((int) string.charAt(!z10 ? i10 : length), 32) <= 0;
                        if (z10) {
                            if (!z11) {
                                break;
                            }
                            length--;
                        } else if (z11) {
                            i10++;
                        } else {
                            z10 = true;
                        }
                    }
                    string = string.subSequence(i10, length + 1).toString();
                }
                if (!TextUtils.isEmpty(string2)) {
                    Intrinsics.checkNotNull(string2);
                    int length2 = string2.length() - 1;
                    int i11 = 0;
                    boolean z12 = false;
                    while (i11 <= length2) {
                        boolean z13 = Intrinsics.compare((int) string2.charAt(!z12 ? i11 : length2), 32) <= 0;
                        if (z12) {
                            if (!z13) {
                                break;
                            }
                            length2--;
                        } else if (z13) {
                            i11++;
                        } else {
                            z12 = true;
                        }
                    }
                    string2 = string2.subSequence(i11, length2 + 1).toString();
                }
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                    Intrinsics.checkNotNull(string);
                    char cCharAt = string.charAt(0);
                    Intrinsics.checkNotNull(string2);
                    char cCharAt2 = string2.charAt(0);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(cCharAt);
                    sb2.append(cCharAt2);
                    return sb2.toString();
                }
                if (!TextUtils.isEmpty(string)) {
                    Intrinsics.checkNotNull(string);
                    return String.valueOf(string.charAt(0));
                }
                if (!TextUtils.isEmpty(string2)) {
                    Intrinsics.checkNotNull(string2);
                    return String.valueOf(string2.charAt(0));
                }
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public final String getInitialsSingle(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            if (TextUtils.isEmpty(name)) {
                return null;
            }
            int length = name.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) name.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            String string = name.subSequence(i10, length + 1).toString();
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = string.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return String.valueOf(upperCase.charAt(0));
        } catch (Exception e10) {
            if (!Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.printStackTrace();
            return null;
        }
    }

    public final String getMobileNumber(Activity activity, String inContactNumber) {
        int i10;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (inContactNumber == null || TextUtils.isEmpty(inContactNumber)) {
            return "";
        }
        int length = inContactNumber.length() - 1;
        int i11 = 0;
        boolean z10 = false;
        while (i11 <= length) {
            boolean z11 = Intrinsics.compare((int) inContactNumber.charAt(!z10 ? i11 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i11++;
            } else {
                z10 = true;
            }
        }
        String strReplace = new Regex("\\p{C}").replace(inContactNumber.subSequence(i11, length + 1).toString(), "");
        String string = activity.getString(KOcix7AQ.mobile_number_prefix_91);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (StringsKt.startsWith$default(strReplace, string, false, 2, (Object) null)) {
            i10 = 3;
        } else {
            String string2 = activity.getString(KOcix7AQ.mobile_number_prefix_0);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i10 = StringsKt.startsWith$default(strReplace, string2, false, 2, (Object) null) ? 1 : 0;
        }
        String strSubstring = strReplace.substring(i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int length2 = strSubstring.length() - 1;
        int i12 = 0;
        boolean z12 = false;
        while (i12 <= length2) {
            boolean z13 = Intrinsics.compare((int) strSubstring.charAt(!z12 ? i12 : length2), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length2--;
            } else if (z13) {
                i12++;
            } else {
                z12 = true;
            }
        }
        return new Regex(" ").replace(strSubstring.subSequence(i12, length2 + 1).toString(), "");
    }

    public final String getNameFromContacts(Context context, String phone) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (!TextUtils.isEmpty(phone)) {
                Uri uriWithAppendedPath = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(phone));
                ContentResolver contentResolver = context.getContentResolver();
                Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                Cursor cursorQuery = contentResolver.query(uriWithAppendedPath, new String[]{"_id", "display_name"}, null, null, null);
                if (cursorQuery == null) {
                    return null;
                }
                String string = null;
                while (cursorQuery.moveToNext() && (string = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"))) == null) {
                }
                cursorQuery.close();
                return string;
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public final double getP2BCommission(double amount, double fixedCommission, double floatRate) {
        double d10 = ((fixedCommission + amount) * floatRate) / (((double) 100) - floatRate);
        try {
            double dRound = round(d10, 2);
            Lx1jI.cSLNcU("RoundMode", "Entered Amount : " + amount + " ,Commission :" + d10 + " ,After round : " + dRound);
            return dRound;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0.0d;
        }
    }

    public final double getP2BTotalAmount(double amount, double commission) {
        double d10 = commission + amount;
        try {
            double dRound = round(d10, 2);
            Lx1jI.cSLNcU("RoundMode", "Entered Amount : " + amount + " ,Total amt :" + d10 + " ,After round : " + dRound);
            return dRound;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0.0d;
        }
    }

    public final double getP2BTotalAmountForPPB(double amount, double commission, double walletBalance) {
        double d10 = amount + commission;
        try {
            double dRound = round(d10, 2);
            if (Double.compare(dRound, walletBalance) > 0) {
                d10 = amount - commission;
                dRound = round(d10, 2);
            }
            Lx1jI.cSLNcU("RoundMode", "Entered Amount : " + amount + " ,Total amt :" + d10 + " ,After round : " + dRound);
            return dRound;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0.0d;
        }
    }

    public final Double getPaytmBalance(R19Com response) {
        double balance = 0.0d;
        if (response == null) {
            return Double.valueOf(0.0d);
        }
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.WALLET_BALANCE_LIST);
        if (stringfromGTM == null) {
            return Wgo6ZTRg.eszJ2B0a.aXYSYCVY(response);
        }
        List listB = response.b();
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<net.one97.paytm.common.entity.wallet.CJRSubWallet>");
        int size = listB.size();
        for (int i10 = 0; i10 < size; i10++) {
            CJRSubWallet cJRSubWallet = (CJRSubWallet) listB.get(i10);
            String subWalletName = cJRSubWallet.getSubWalletName();
            Intrinsics.checkNotNullExpressionValue(subWalletName, "getSubWalletName(...)");
            if (StringsKt.contains$default((CharSequence) stringfromGTM, (CharSequence) subWalletName, false, 2, (Object) null)) {
                balance += cJRSubWallet.getBalance();
            }
        }
        return Double.valueOf(balance);
    }

    public final String getPrefGVAndWalletCombinedBalance(Context context) {
        if (context == null) {
            return null;
        }
        String strZDWsfFRp = AZpXlk8.eszJ2B0a.zDWsfFRp(context.getApplicationContext(), AddMoneyConstants.PREF_KEY_WALLET__GV_BALANCE, "", false);
        if (Intrinsics.areEqual(strZDWsfFRp, "")) {
            return null;
        }
        return strZDWsfFRp;
    }

    public final String getPrefMainWalletBalance(Context context) {
        if (context == null) {
            return null;
        }
        String strZDWsfFRp = AZpXlk8.eszJ2B0a.zDWsfFRp(context.getApplicationContext(), AddMoneyConstants.PREF_KEY_MAIN_WALLET_BALANCE, "", false);
        if (Intrinsics.areEqual(strZDWsfFRp, "")) {
            return null;
        }
        return strZDWsfFRp;
    }

    public final boolean getPrefPendingRequestsListUpdateRequired(Context context) {
        if (context != null) {
            return AZpXlk8.eszJ2B0a.osx7Pl0E(context.getApplicationContext(), SFMiYa.PREF_KEY_PENDING_REQUESTS_LIST_UPDATE_REQUIRED, false, true);
        }
        return false;
    }

    public final boolean getPrefRefundSetting(Context context) {
        if (context != null) {
            return AZpXlk8.eszJ2B0a.osx7Pl0E(context.getApplicationContext(), "add_money_refund_setting", false, true);
        }
        return false;
    }

    public final boolean getPrefShowWalletAppAdBanner(Context context) {
        if (context != null) {
            return AZpXlk8.eszJ2B0a.osx7Pl0E(context.getApplicationContext(), SFMiYa.PREF_KEY_SHOW_WALLET_APP_AD_BANNER, true, true);
        }
        return false;
    }

    public final String getPrefVoucherBalance(Context context) {
        if (context == null) {
            return null;
        }
        String strZDWsfFRp = AZpXlk8.eszJ2B0a.zDWsfFRp(context.getApplicationContext(), "pref_key_voucher_balance", "", true);
        if (Intrinsics.areEqual(strZDWsfFRp, "")) {
            return null;
        }
        return strZDWsfFRp;
    }

    public final String getPrefWalletBalance(Context context) {
        if (context == null) {
            return null;
        }
        String strZDWsfFRp = AZpXlk8.eszJ2B0a.zDWsfFRp(context.getApplicationContext(), "pref_key_wallet_balance", "", true);
        if (Intrinsics.areEqual(strZDWsfFRp, "")) {
            return null;
        }
        return strZDWsfFRp;
    }

    public final boolean getPrefYourRequestsListUpdateRequired(Context context) {
        if (context != null) {
            return AZpXlk8.eszJ2B0a.osx7Pl0E(context.getApplicationContext(), SFMiYa.PREF_KEY_YOUR_REQUESTS_LIST_UPDATE_REQUIRED, false, true);
        }
        return false;
    }

    public final String getQRInfoRequestBody(String code) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("qrCodeId", code);
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(jCurrentTimeMillis);
                jSONObject2.put("scanCompletedTime", sb2.toString());
                jSONObject.put("request", jSONObject2);
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            } catch (Exception e10) {
                e10.printStackTrace();
                String string2 = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return string2;
            }
        } catch (Throwable unused) {
            String string3 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            return string3;
        }
    }

    public final String getWalletGrade(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return "";
        }
        String strZDWsfFRp = AZpXlk8.eszJ2B0a.zDWsfFRp(context.getApplicationContext(), "kyc_state", "", true);
        Intrinsics.checkNotNull(strZDWsfFRp);
        return strZDWsfFRp;
    }

    public final Dialog getWalletStyleProgressDialog(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(1);
            dialog.setCancelable(false);
            dialog.setContentView(UpCEL.wallet_lyt_progress_bar);
            Window window = dialog.getWindow();
            Intrinsics.checkNotNull(window);
            window.setBackgroundDrawableResource(GOEop.transparent);
            return dialog;
        } catch (Exception e10) {
            if (!Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.printStackTrace();
            return null;
        }
    }

    public final boolean isAddMoneyDefferedFlowEnabled() {
        return AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getBooleanfromGTM("isToUseDeferedFlowForAddMoney", true);
    }

    public final boolean isAppInstalled(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNull(packageName);
            packageManager.getApplicationInfo(packageName, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public final boolean isCompatibleWithMaxVersion(Context context, String maxVersion) {
        Intrinsics.checkNotNullParameter(maxVersion, "maxVersion");
        String strANB31q = Lx1jI.aNB31q(context);
        Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
        return compareMaxAndAppVersion(maxVersion, strANB31q);
    }

    public final boolean isCompatibleWithMinVersion(Context context, String minVersion) {
        Intrinsics.checkNotNullParameter(minVersion, "minVersion");
        String strANB31q = Lx1jI.aNB31q(context);
        Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
        return compareMinAndAppVersion(minVersion, strANB31q);
    }

    public final boolean isFeatureCompatibleWithMaxVersion(String maxVersion, String appVersion) {
        Intrinsics.checkNotNullParameter(maxVersion, "maxVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        return compareMaxAndAppVersion(maxVersion, appVersion);
    }

    public final boolean isFeatureCompatibleWithMinVersion(String minVersion, String appVersion) {
        Intrinsics.checkNotNullParameter(minVersion, "minVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        return compareMinAndAppVersion(minVersion, appVersion);
    }

    public final boolean isValidAmount(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        try {
            return !TextUtils.isEmpty(amount) && Double.parseDouble(amount) > 0.0d;
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public final boolean isValidAmountForUpi(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        try {
            if (TextUtils.isEmpty(amount)) {
                return false;
            }
            double d10 = Double.parseDouble(amount);
            return d10 >= 1.0d && d10 <= 100000.0d;
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public final boolean isValidEmail(String emailId) {
        return Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*(\\+[_A-Za-z0-9-]+){0,1}@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$").matcher(emailId).find();
    }

    public final boolean isValidMerchantId(String merchantId) {
        return Pattern.compile("^[1-9][0-9]{11}$").matcher(merchantId).find();
    }

    public final boolean isValidMobile(String mobileNumber) {
        return Pattern.compile("^([6,7,8,9]{1}+[0-9]{9})$").matcher(mobileNumber).find();
    }

    public final boolean isValidNumericAccountNumber(String accNumber) {
        Intrinsics.checkNotNullParameter(accNumber, "accNumber");
        if (!TextUtils.isEmpty(accNumber)) {
            int length = accNumber.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) accNumber.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (accNumber.subSequence(i10, length + 1).toString().length() > 6) {
                int length2 = accNumber.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = Intrinsics.compare((int) accNumber.charAt(!z12 ? i11 : length2), 32) <= 0;
                    if (z12) {
                        if (!z13) {
                            break;
                        }
                        length2--;
                    } else if (z13) {
                        i11++;
                    } else {
                        z12 = true;
                    }
                }
                if (accNumber.subSequence(i11, length2 + 1).toString().length() <= 18) {
                    int length3 = accNumber.length() - 1;
                    int i12 = 0;
                    boolean z14 = false;
                    while (i12 <= length3) {
                        boolean z15 = Intrinsics.compare((int) accNumber.charAt(!z14 ? i12 : length3), 32) <= 0;
                        if (z14) {
                            if (!z15) {
                                break;
                            }
                            length3--;
                        } else if (z15) {
                            i12++;
                        } else {
                            z14 = true;
                        }
                    }
                    if (new Regex("[0123456789]").replace(accNumber.subSequence(i12, length3 + 1).toString(), "").length() == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean isValidP2BAccountNumber(String accNumber) {
        Intrinsics.checkNotNullParameter(accNumber, "accNumber");
        if (!TextUtils.isEmpty(accNumber)) {
            int length = accNumber.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) accNumber.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (accNumber.subSequence(i10, length + 1).toString().length() >= 6) {
                int length2 = accNumber.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = Intrinsics.compare((int) accNumber.charAt(!z12 ? i11 : length2), 32) <= 0;
                    if (z12) {
                        if (!z13) {
                            break;
                        }
                        length2--;
                    } else if (z13) {
                        i11++;
                    } else {
                        z12 = true;
                    }
                }
                if (accNumber.subSequence(i11, length2 + 1).toString().length() <= 18) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isValidP2BAccountNumberForMoneyTransfer(String accNumber) {
        Intrinsics.checkNotNullParameter(accNumber, "accNumber");
        if (!TextUtils.isEmpty(accNumber)) {
            int length = accNumber.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) accNumber.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (accNumber.subSequence(i10, length + 1).toString().length() >= 6) {
                int length2 = accNumber.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = Intrinsics.compare((int) accNumber.charAt(!z12 ? i11 : length2), 32) <= 0;
                    if (z12) {
                        if (!z13) {
                            break;
                        }
                        length2--;
                    } else if (z13) {
                        i11++;
                    } else {
                        z12 = true;
                    }
                }
                if (accNumber.subSequence(i11, length2 + 1).toString().length() <= 18) {
                    int length3 = accNumber.length() - 1;
                    int i12 = 0;
                    boolean z14 = false;
                    while (i12 <= length3) {
                        boolean z15 = Intrinsics.compare((int) accNumber.charAt(!z14 ? i12 : length3), 32) <= 0;
                        if (z14) {
                            if (!z15) {
                                break;
                            }
                            length3--;
                        } else if (z15) {
                            i12++;
                        } else {
                            z14 = true;
                        }
                    }
                    if (new Regex("[ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789]").replace(accNumber.subSequence(i12, length3 + 1).toString(), "").length() == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean isValidP2BAmount(String amount, double minAmount, double maxAmount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        try {
            if (TextUtils.isEmpty(amount)) {
                return false;
            }
            double d10 = Double.parseDouble(amount);
            if (maxAmount <= 0.0d) {
                return true;
            }
            return d10 >= minAmount && d10 <= maxAmount;
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0054  */
    public final String parseMobikwikNumber(String qrData) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(qrData, "qrData");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = qrData.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.startsWith$default(lowerCase, SFMiYa.MOBIKWIK_PREFIX, false, 2, (Object) null)) {
            String[] strArr = (String[]) StringsKt.split$default((CharSequence) qrData, new String[]{SFMiYa.EQUAL_TO}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr.length > 1) {
                strSubstring = new Regex("^\"|\"$").replace(strArr[1], "");
                if (strSubstring.length() < 10) {
                    strSubstring = null;
                }
            } else {
                strSubstring = null;
            }
            if (!TextUtils.isEmpty(strSubstring)) {
                Intrinsics.checkNotNull(strSubstring);
                if (StringsKt.startsWith$default(strSubstring, ku.XbU7b.ANY_NON_NULL_MARKER, false, 2, (Object) null) && strSubstring.length() == 13) {
                    strSubstring = strSubstring.substring(3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else if (strSubstring.length() == 12) {
                    strSubstring = strSubstring.substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else if (strSubstring.length() == 11) {
                    strSubstring = strSubstring.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
            }
        } else {
            strSubstring = null;
        }
        if (Lx1jI.xh7Miikf(strSubstring, null, false)) {
            return strSubstring;
        }
        return null;
    }

    public final String removeSpaceAndBracketP2P(Activity activity, String inContactNumber) {
        Intrinsics.checkNotNullParameter(inContactNumber, "inContactNumber");
        if (TextUtils.isEmpty(inContactNumber)) {
            return "";
        }
        int length = inContactNumber.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) inContactNumber.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return new Regex(" ").replace(new Regex("[^\\d+]").replace(inContactNumber.subSequence(i10, length + 1).toString(), ""), "");
    }

    public final double round(double value, int places) {
        return places < 0 ? value : new BigDecimal(value).setScale(places, RoundingMode.HALF_UP).doubleValue();
    }

    public final String roundOffString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.charAt(0) == '.') {
            value = "0" + value;
        }
        if (TextUtils.isEmpty(value)) {
            return "";
        }
        if (StringsKt.contains$default((CharSequence) value, (CharSequence) ".", false, 2, (Object) null)) {
            return value;
        }
        return value + ".00";
    }

    public final void setPrefMainWalletBalance(Context context, String value) {
        if (context != null) {
            AZpXlk8.eszJ2B0a.zPJpxWz(context.getApplicationContext(), AddMoneyConstants.PREF_KEY_MAIN_WALLET_BALANCE, value, false);
        }
    }

    public final void setPrefPendingRequestsListUpdateRequired(Context context, boolean value) {
        if (context != null) {
            AZpXlk8.eszJ2B0a.qLLw0g(context.getApplicationContext(), SFMiYa.PREF_KEY_PENDING_REQUESTS_LIST_UPDATE_REQUIRED, value, true);
        }
    }

    public final void setPrefRefundSetting(Context context, boolean value) {
        if (context != null) {
            AZpXlk8.eszJ2B0a.qLLw0g(context.getApplicationContext(), "add_money_refund_setting", value, true);
        }
    }

    public final void setPrefShowWalletAppAdBanner(Context context, boolean value) {
        if (context != null) {
            AZpXlk8.eszJ2B0a.qLLw0g(context.getApplicationContext(), SFMiYa.PREF_KEY_SHOW_WALLET_APP_AD_BANNER, value, true);
        }
    }

    public final void setPrefVoucherBalance(Context context, double value) {
        try {
            String strMam7B = Lx1jI.mam7B(Double.valueOf(value));
            Intrinsics.checkNotNullExpressionValue(strMam7B, "priceToString(...)");
            setPrefVoucherBalance(context, strMam7B);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public final void setPrefWalletAndGvBalance(Context appContext, double balance) {
        try {
            String strMam7B = Lx1jI.mam7B(Double.valueOf(balance));
            Intrinsics.checkNotNullExpressionValue(strMam7B, "priceToString(...)");
            setPrefWalletGvWalletBalance(appContext, strMam7B);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public final void setPrefWalletBalance(Context context, Double value) {
        try {
            String strMam7B = Lx1jI.mam7B(value);
            Intrinsics.checkNotNullExpressionValue(strMam7B, "priceToString(...)");
            setPrefWalletBalance(context, strMam7B);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public final void setPrefYourRequestsListUpdateRequired(Context context, boolean value) {
        if (context != null) {
            AZpXlk8.eszJ2B0a.qLLw0g(context.getApplicationContext(), SFMiYa.PREF_KEY_YOUR_REQUESTS_LIST_UPDATE_REQUIRED, value, true);
        }
    }

    public final void setPreviousSelectionInPreferences(Context context, String previousSelection) {
        Intrinsics.checkNotNullParameter(context, "context");
        AZpXlk8.eszJ2B0a.zPJpxWz(context.getApplicationContext(), AddMoneyConstants.ADD_MONEY_SUBSCRIPTION_PREVIOUS_SELECTION, previousSelection, true);
    }

    public final void setWalletGrade(Context context, NTSBUX cashWallet) {
        if (cashWallet == null || cashWallet.a() == null || IJQvNt.aXYSYCVY(cashWallet.a().d())) {
            return;
        }
        setWalletGrade(context, cashWallet.a().d());
    }

    public final void showCustomAlert(Activity context, String title, String message) {
        if (context != null) {
            try {
                if (context.isFinishing()) {
                    return;
                }
                if (title == null || title.length() == 0) {
                    title = "Something went wrong. Please try after some time.";
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle(title);
                if (message == null) {
                    message = "";
                }
                builder.setMessage(message);
                builder.setPositiveButton(context.getResources().getString(KOcix7AQ.f2581ok), new DialogInterface.OnClickListener() { // from class: o9.LNd998w
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        dialogInterface.cancel();
                    }
                });
                builder.setCancelable(true);
                if (context.isFinishing()) {
                    return;
                }
                builder.show();
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
            }
        }
    }

    public final void showNetworkErrorAlert(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        showCustomAlert(activity, activity.getResources().getString(KOcix7AQ.no_connection), activity.getResources().getString(KOcix7AQ.no_internet), null);
    }

    public final void socialSharing(Context context, String packageName, String msg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.setPackage(packageName);
        intent.putExtra("android.intent.extra.TEXT", msg);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e10) {
            e10.printStackTrace();
        }
    }

    public final Map<String, String> splitQuery(String url) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(url, "url");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : (String[]) StringsKt.split$default((CharSequence) url, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0])) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, SFMiYa.EQUAL_TO, 0, false, 6, (Object) null);
            String strSubstring = str.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
            String strSubstring2 = str.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            linkedHashMap.put(strDecode, URLDecoder.decode(strSubstring2, "UTF-8"));
        }
        return linkedHashMap;
    }

    public final void updateAmount(String amount, TextView txt) {
        String str;
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(txt, "txt");
        try {
            Typeface typefaceCreate = (txt.getTypeface() == null || txt.getTypeface() != null) ? Typeface.create("sans-serif-medium", 1) : null;
            Typeface typefaceCreate2 = (txt.getTypeface() == null || txt.getTypeface() != null) ? Typeface.create("sans-serif-light", 0) : null;
            String[] strArr = (String[]) StringsKt.split$default((CharSequence) amount, new String[]{"\\."}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr != null && strArr.length >= 1) {
                int length = strArr[0].length();
                if (strArr.length == 1) {
                    str = amount + ".00";
                } else {
                    str = amount;
                }
                int length2 = str.length();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate), 0, length, 34);
                spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate2), length, length2, 34);
                txt.setText(spannableStringBuilder);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void updateAmountForPassbookAnimation(String amount, TextView txt) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(txt, "txt");
        if (TextUtils.isEmpty(amount)) {
            return;
        }
        try {
            Typeface typefaceCreate = (txt.getTypeface() == null || txt.getTypeface() != null) ? Typeface.create("sans-serif-medium", 1) : null;
            Typeface typefaceCreate2 = (txt.getTypeface() == null || txt.getTypeface() != null) ? Typeface.create("sans-serif-light", 0) : null;
            String[] strArr = (String[]) StringsKt.split$default((CharSequence) amount, new String[]{"\\."}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr != null && strArr.length >= 1) {
                int length = strArr[0].length();
                int length2 = amount.length();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(amount);
                spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate), 0, length, 34);
                if (StringsKt.contains$default((CharSequence) amount, (CharSequence) ".", false, 2, (Object) null)) {
                    spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate2), length, length2, 34);
                }
                txt.setText(spannableStringBuilder);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void updateOderIdForMerchant(String orderId, TextView txt) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(txt, "txt");
        try {
            Typeface typefaceCreate = (txt.getTypeface() == null || txt.getTypeface() != null) ? Typeface.create("sans-serif-medium", 1) : null;
            Typeface typefaceCreate2 = (txt.getTypeface() == null || txt.getTypeface() != null) ? Typeface.create("sans-serif-light", 0) : null;
            String strSubstring = orderId.substring(0, orderId.length() - 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = orderId.substring(orderId.length() - 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String str = new String[]{strSubstring, strSubstring2}[0];
            Intrinsics.checkNotNull(str);
            int length = str.length();
            int length2 = orderId.length();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(orderId);
            spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate2), 0, length, 34);
            spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate), length, length2, 34);
            txt.setText(spannableStringBuilder);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final boolean validateSelectedContact(Activity activity, String no2, TextView accountView) {
        Intrinsics.checkNotNullParameter(no2, "no");
        Intrinsics.checkNotNullParameter(accountView, "accountView");
        if (activity == null) {
            return false;
        }
        try {
            String mobileNumber = getMobileNumber(activity, StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(no2, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null), " ", "", false, 4, (Object) null), "(", "", false, 4, (Object) null), ")", "", false, 4, (Object) null));
            accountView.setText(mobileNumber);
            return mobileNumber != null && isValidMobile(mobileNumber);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
            return false;
        }
    }

    public final String getPreviousSelectionInPreferences(Context context) {
        Intrinsics.checkNotNullParameter(context, LXsi.RLGQSOszILYQz);
        return AZpXlk8.eszJ2B0a.zDWsfFRp(context.getApplicationContext(), AddMoneyConstants.ADD_MONEY_SUBSCRIPTION_PREVIOUS_SELECTION, "", true);
    }

    public final void setPrefMainWalletBalance(Context appContext, double paytmWalletBalance) {
        try {
            String strMam7B = Lx1jI.mam7B(Double.valueOf(paytmWalletBalance));
            Intrinsics.checkNotNullExpressionValue(strMam7B, "priceToString(...)");
            setPrefMainWalletBalance(appContext, strMam7B);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    private final void setPrefVoucherBalance(Context context, String value) {
        if (context != null) {
            AZpXlk8.eszJ2B0a.zPJpxWz(context.getApplicationContext(), "pref_key_voucher_balance", value, true);
        }
    }

    private final void setPrefWalletBalance(Context context, String value) {
        if (context != null) {
            AZpXlk8.eszJ2B0a.zPJpxWz(context.getApplicationContext(), "pref_key_wallet_balance", value, true);
        }
    }

    public final void setWalletGrade(Context context, String minKycStatus) {
        if (context != null) {
            AZpXlk8.eszJ2B0a.zPJpxWz(context.getApplicationContext(), "kyc_state", minKycStatus, true);
        }
    }

    public final void showNetworkErrorAlert(final Activity activity, final Request<PBNetworkDataModel> request) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle(activity.getResources().getString(KOcix7AQ.no_connection));
        builder.setMessage(activity.getResources().getString(KOcix7AQ.no_internet));
        builder.setPositiveButton(activity.getResources().getString(KOcix7AQ.network_retry_yes), new DialogInterface.OnClickListener() { // from class: o9.RFQ3AA8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                CJRWalletUtility.showNetworkErrorAlert$lambda$0(activity, request, dialogInterface, i10);
            }
        });
        builder.setCancelable(true);
        builder.show();
    }

    public final String convertDateFormat(String strDate, String formatTo) {
        Intrinsics.checkNotNullParameter(strDate, "strDate");
        String str = new SimpleDateFormat(formatTo).format(new Date(Long.parseLong(strDate)));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void showCustomAlert(Activity context, String title, String message, DialogInterface.OnClickListener positivelictener) {
        if (context != null) {
            try {
                if (context.isFinishing()) {
                    return;
                }
                if (title == null) {
                    title = "";
                }
                if (message == null) {
                    message = "";
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle(title);
                builder.setMessage(message);
                builder.setPositiveButton(context.getResources().getString(KOcix7AQ.f2581ok), positivelictener);
                builder.setCancelable(false);
                builder.show();
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
            }
        }
    }
}

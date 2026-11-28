package com.paytmbank.walletnew.passbook.utility;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Patterns;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.FileProvider;
import com.paytm.utility.CustomTypefaceSpan;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.walletnew.AZpXlk8;
import com.paytmbank.walletnew.G3aFYR0;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.HPlog;
import com.paytmbank.walletnew.JmDWKvbs;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.NaInibRC;
import com.paytmbank.walletnew.QeEV5ji;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.XFqk1;
import com.paytmbank.walletnew.XrElQq;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import easypay.manager.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VI3TfJlk;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MerchantChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.BgOcqi;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002Ó\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001d\u001a\u00020\u001e2\b\b\u0001\u0010\u001f\u001a\u00020\u001eJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u001a\u0010$\u001a\u0004\u0018\u00010\u00052\b\b\u0001\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0005J\u0012\u0010$\u001a\u0004\u0018\u00010\u00052\b\b\u0001\u0010%\u001a\u00020\u001eJ\u0013\u0010'\u001a\n (*\u0004\u0018\u00010\u00050\u0005¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020!2\b\u0010+\u001a\u0004\u0018\u00010\u0005J\u0010\u0010,\u001a\u0004\u0018\u00010\u00182\u0006\u0010-\u001a\u00020\u0005J\u0018\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0005J\u000e\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020#J\u0010\u00105\u001a\u00020\u001e2\b\u00106\u001a\u0004\u0018\u00010\u0005J\u0010\u00107\u001a\u00020\u001e2\b\u00108\u001a\u0004\u0018\u00010\u0005J\u001f\u00109\u001a\u00020/2\u0012\u0010:\u001a\n\u0012\u0006\b\u0001\u0012\u00020<0;\"\u00020<¢\u0006\u0002\u0010=J\u001c\u0010>\u001a\u00020/2\u0006\u0010?\u001a\u00020@2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020/0BJ\u0018\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010\u0005J\u001c\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\b\u0010I\u001a\u0004\u0018\u00010\u0005J\u0012\u0010J\u001a\u00020\u0005*\u00020K2\u0006\u0010D\u001a\u00020EJ\u001a\u0010L\u001a\u0004\u0018\u00010M2\b\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010N\u001a\u00020\u001eJ.\u0010O\u001a\u00020/2\u0006\u0010P\u001a\u00020E2\u0006\u0010Q\u001a\u00020R2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u001e2\u0006\u0010T\u001a\u00020\u0005J2\u0010U\u001a\n\u0018\u00010Vj\u0004\u0018\u0001`W2\"\u0010X\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Yj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`ZJ$\u0010[\u001a\u00020/2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010\\\u001a\u0004\u0018\u00010\u00052\b\u0010]\u001a\u0004\u0018\u00010\u0005J\n\u0010^\u001a\u00020!*\u00020EJ\u0012\u0010_\u001a\u00020#2\b\u0010`\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010a\u001a\u0004\u0018\u00010\u00052\b\u0010b\u001a\u0004\u0018\u00010\u0005J\u001a\u0010c\u001a\u0004\u0018\u00010M2\u0006\u0010D\u001a\u00020E2\b\u0010d\u001a\u0004\u0018\u00010RJ\u001c\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050f2\b\u0010g\u001a\u0004\u0018\u00010\u0005J\n\u0010h\u001a\u00020/*\u00020iJ&\u0010j\u001a\u00020/*\u00020E2\u0006\u0010k\u001a\u00020\u00052\b\u0010l\u001a\u0004\u0018\u00010m2\b\u0010n\u001a\u0004\u0018\u00010oJ\u0012\u0010p\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0qJ\u000e\u0010r\u001a\u00020!2\u0006\u0010s\u001a\u00020\u0005J\u0010\u0010t\u001a\u00020!2\b\u0010u\u001a\u0004\u0018\u00010\u0005J\u0010\u0010v\u001a\u00020!2\b\u0010w\u001a\u0004\u0018\u00010\u0005J \u0010x\u001a\u0004\u0018\u00010M2\u0006\u0010y\u001a\u00020<2\u0006\u0010z\u001a\u00020\u001e2\u0006\u0010{\u001a\u00020\u001eJ\u0010\u0010|\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010}J\u001e\u0010\u0084\u0001\u001a\u00020/2\u0006\u0010D\u001a\u00020E2\r\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020/0BJ\u0007\u0010\u0086\u0001\u001a\u00020/J\u0015\u0010\u0087\u0001\u001a\u00020/*\u0002012\b\u0010&\u001a\u0004\u0018\u00010\u0005J0\u0010\u0088\u0001\u001a\u00020/*\u0002012\b\u0010\u0089\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008b\u0001\u001a\u00020M2\u0007\u0010\u008c\u0001\u001a\u00020\u001e2\u0007\u0010\u008d\u0001\u001a\u00020!JY\u0010\u008e\u0001\u001a\u00020/*\u0002012\b\u0010\u008f\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008b\u0001\u001a\u00020M2\u0006\u0010z\u001a\u00020\u001e2\u0006\u0010{\u001a\u00020\u001e2\u0007\u0010\u008d\u0001\u001a\u00020!2\t\b\u0002\u0010\u0090\u0001\u001a\u00020!2\n\b\u0002\u0010\u0091\u0001\u001a\u00030\u0092\u00012\t\b\u0002\u0010\u0093\u0001\u001a\u00020\u0005Jg\u0010\u008e\u0001\u001a\u00020/*\u0002012\b\u0010\u008f\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008b\u0001\u001a\u00020M2\u0006\u0010z\u001a\u00020\u001e2\u0006\u0010{\u001a\u00020\u001e2\u0007\u0010\u008d\u0001\u001a\u00020!2\t\b\u0002\u0010\u0090\u0001\u001a\u00020!2\n\b\u0002\u0010\u0091\u0001\u001a\u00030\u0092\u00012\t\b\u0002\u0010\u0093\u0001\u001a\u00020\u00052\f\b\u0002\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001J:\u0010\u0096\u0001\u001a\u00020/*\u0002012\u0007\u0010\u0097\u0001\u001a\u00020M2\u0006\u0010z\u001a\u00020\u001e2\u0006\u0010{\u001a\u00020\u001e2\b\u0010\u0091\u0001\u001a\u00030\u0092\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001Jc\u0010\u0098\u0001\u001a\u00030\u008a\u0001*\u0002012\b\u0010\u008f\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008b\u0001\u001a\u00020M2\u0006\u0010z\u001a\u00020\u001e2\u0006\u0010{\u001a\u00020\u001e2\u0007\u0010\u008d\u0001\u001a\u00020!2\t\b\u0002\u0010\u0090\u0001\u001a\u00020!2\n\b\u0002\u0010\u0091\u0001\u001a\u00030\u0092\u00012\t\b\u0002\u0010\u0093\u0001\u001a\u00020\u0005H\u0086@¢\u0006\u0003\u0010\u0099\u0001J\u0018\u0010\u009a\u0001\u001a\u00030\u008a\u00012\u0006\u0010F\u001a\u00020\u00052\u0006\u0010D\u001a\u00020EJ\u0013\u0010\u009b\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u0005H\u0002J\t\u0010\u009d\u0001\u001a\u00020!H\u0007J\u001c\u0010\u009e\u0001\u001a\u0004\u0018\u00010R2\u0006\u0010D\u001a\u00020E2\u0007\u0010\u008b\u0001\u001a\u00020MH\u0007J\u001c\u0010\u009f\u0001\u001a\u0004\u0018\u00010R2\u0006\u0010D\u001a\u00020E2\u0007\u0010 \u0001\u001a\u00020MH\u0002J\u001d\u0010¡\u0001\u001a\u0004\u0018\u00010R2\u0007\u0010¢\u0001\u001a\u00020E2\u0007\u0010\u008b\u0001\u001a\u00020MH\u0003J\u0011\u0010£\u0001\u001a\u00020/2\b\u0010¤\u0001\u001a\u00030¥\u0001J\u0014\u0010¦\u0001\u001a\u0005\u0018\u00010§\u00012\b\u0010\u0097\u0001\u001a\u00030¨\u0001J\u0016\u0010©\u0001\u001a\u0005\u0018\u00010ª\u00012\b\u0010«\u0001\u001a\u00030ª\u0001H\u0002J\u0012\u0010¬\u0001\u001a\u00020#2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0005J\u0012\u0010®\u0001\u001a\u00020!2\t\u0010«\u0001\u001a\u0004\u0018\u00010\u0005J\u0014\u0010¯\u0001\u001a\u00020!2\t\u0010«\u0001\u001a\u0004\u0018\u00010\u0005H\u0002J\u000f\u0010°\u0001\u001a\u00020!2\u0006\u0010D\u001a\u00020EJ0\u0010±\u0001\u001a\u00020!\"\u0005\b\u0000\u0010²\u00012\u000f\u0010³\u0001\u001a\n\u0012\u0005\u0012\u0003H²\u00010´\u00012\u000f\u0010µ\u0001\u001a\n\u0012\u0005\u0012\u0003H²\u00010´\u0001J\u000b\u0010¶\u0001\u001a\u0004\u0018\u00010\u0005H\u0002J'\u0010·\u0001\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0018\u00010¸\u0001j\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u0001`¹\u00012\u0006\u0010D\u001a\u00020EH\u0002J#\u0010º\u0001\u001a\u0004\u0018\u00010#2\u0007\u0010»\u0001\u001a\u00020\u00052\t\u0010¼\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0003\u0010½\u0001J7\u0010¾\u0001\u001a\f\u0018\u00010¿\u0001j\u0005\u0018\u0001`À\u00012\"\u0010X\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Yj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`ZH\u0002J-\u0010Á\u0001\u001a\u00020!2\"\u0010X\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Yj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`ZH\u0002J-\u0010Â\u0001\u001a\u00020!2\"\u0010X\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Yj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`ZH\u0002J-\u0010Ã\u0001\u001a\u00020!2\"\u0010X\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Yj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`ZH\u0002J-\u0010Ä\u0001\u001a\u00020!2\"\u0010X\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Yj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`ZH\u0002J$\u0010\u009a\u0001\u001a\u00020\u0005*\u00020\u00052\n\b\u0002\u0010D\u001a\u0004\u0018\u00010E2\u000b\b\u0002\u0010Å\u0001\u001a\u0004\u0018\u00010\u0005J\u001e\u0010Æ\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010b\u001a\u0004\u0018\u00010\u00052\t\u0010Ç\u0001\u001a\u0004\u0018\u00010\u0005J\u001d\u0010È\u0001\u001a\u00020!2\b\u0010É\u0001\u001a\u00030ª\u00012\b\u0010Ê\u0001\u001a\u00030ª\u0001H\u0002J\u000f\u0010Ë\u0001\u001a\u00020!2\u0006\u0010D\u001a\u00020EJ\u0011\u0010Ì\u0001\u001a\u00020!2\b\u0010+\u001a\u0004\u0018\u00010\u0005J\u0012\u0010Í\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010Î\u0001\u001a\u00020\u0005J\u0011\u0010Ï\u0001\u001a\u00020\u001e2\b\u0010b\u001a\u0004\u0018\u00010\u0005J\u0013\u0010Ð\u0001\u001a\u00020/*\u0002012\u0006\u0010\u001f\u001a\u00020\u001eJ\u000b\u0010Ñ\u0001\u001a\u00020/*\u00020iJ\u000b\u0010Ò\u0001\u001a\u00020/*\u00020iR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010~\u001a\u00020\u007fX\u0086.¢\u0006\u0012\n\u0000\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006Ô\u0001"}, d2 = {"Lcom/paytmbank/walletnew/passbook/utility/PassbookAppUtils;", "", "<init>", "()V", "TYPE_URL", "", "TYPE_STRING", "TYPE_KYC", "TYPE_KYC_IMAGE", "TYPE_KYC_INITIALS", "TYPE_PHONENUMBER", "TYPE_CONTACT_NAME", "TYPE_CONTACT_INITIALS", "KEY_IMAGE", "KEY_VALUE", "NODE_STATUS_SUCCESS", "NODE_STATUS_FAILED", "NODE_STATUS_PENDING", "CTA_LINK", "CTA_PRIMARY", "CTA_SECONDARY", "CTA_SUCCESS", "DATE_FORMAT", "sdf", "Ljava/text/SimpleDateFormat;", "getSdf", "()Ljava/text/SimpleDateFormat;", "sdf$delegate", "Lkotlin/Lazy;", "getColorInt", "", "color", "isTodayOrYesterday", "", "dateInMillis", "", "getResourceString", "resId", "text", "getAppLanguage", "kotlin.jvm.PlatformType", "()Ljava/lang/String;", "isUserEligible", "userId", "getDateFormat", "pattern", "setCTABg", "", "cta", "Landroid/widget/TextView;", "ctaType", "getLastUpdatedTime", "lastTime", "getButtonStyle", "type", "getStatusIcon", "status", "showAll", SFAsyncDataSourceManager.DESTINATION_VIEWS, "", "Landroid/view/View;", "([Landroid/view/View;)V", "checkStoragePermission", "activity", "Landroid/app/Activity;", "executeRunnable", "Lkotlin/Function0;", "convertAmountIntoWords", "context", "Landroid/content/Context;", "amount", "getValueOrFallback", "value", "fallbackString", "rupeePrefix", "Ljava/math/BigDecimal;", "getBitmapFromVectorDrawable", "Landroid/graphics/Bitmap;", "drawableId", "shareScreenImage", "mContext", "uri", "Landroid/net/Uri;", "subjectValue", "title", "getChatUser", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "Lcom/paytmbank/walletnew/walletlibalias/WalletChatPayeeUser;", Item.CTA_URL_TYPE_MAP, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "copyDataToClipboard", "textToCopy", "messageToShow", "isLocationPermissionAllowed", "getEpochFromTxnDate", "txnDate", "getColorHexByKey", "key", "getBitmapFromContactPhotoURI", "photoURI", "createKeyValuePairsForDeeplinkQueryParameters", "", "deeplinkQuery", "setColorFilterLink", "Landroid/widget/ImageView;", "loadFooterPoweredByLogoUrl", SFMiYa.KEY_CONTACT_IMAGEURL, "footerLL", "Landroidx/appcompat/widget/LinearLayoutCompat;", "footerIV", "Landroidx/appcompat/widget/AppCompatImageView;", "getDeviceWidthAndHeight", "Lkotlin/Pair;", "isValidUrl", "urlString", "isValidCTA", "deepLink", "isUrlOrDeepLink", "url", "viewToBitmap", SFConstants.VIEW, SFMiYa.WIDTH, "height", "getUserName", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mProgressDialog", "Landroid/app/Dialog;", "getMProgressDialog", "()Landroid/app/Dialog;", "setMProgressDialog", "(Landroid/app/Dialog;)V", "showCancelableProgressDialog", "callback", "hideCancelableProgressDialog", "setTrimmedText", "setImageAfterAmountText", "amountText", "Landroid/text/SpannableStringBuilder;", "bitmap", "size", "extraSpace", "setImageAfterText", "builder", "normalSpacing", "dynamicSpacing", "", "textAndImageSpacing", "clickableSpan", "Landroid/text/style/ClickableSpan;", "setLastWordAlongWithIcon", "it", "setImageAfterTextSuspendable", "(Landroid/widget/TextView;Landroid/text/SpannableStringBuilder;Landroid/graphics/Bitmap;IIZZFLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAmount", "getFormattedAmount", "strValue", "isVersionQAndAbove", "getUriFromBitmapLegacyOrQ", "getUriFromBitMap", "cacheBmp", "getUriFromBitMapInQAndAbove", "appContext", "changeStatusBarColor", "mWindow", "Landroid/view/Window;", "getJsonFromString", "Lorg/json/JSONObject;", "", "getEndOfDay", "Ljava/util/Date;", "date", "getTimestampFromDateString", "strDate", "isValidDate", "checkDate", "isInternetAvailableWithDialog", "isEqual", "T", "first", "", "second", "getPaytmUserName", "getSearchTextHintList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getEpochFromDate", "dateValue", "timeValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;", "getChatChannelType", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatUserType;", "Lcom/paytmbank/walletnew/walletlibalias/WalletChatUserType;", "isChatChannelTypeCustomer", "isChatChannelTypeMerchant", "isChatChannelTypeVPA", "isChatChannelTypeBank", "merchantCurrency", "getStringFromGTMWithDefaultValue", "defaultValue", "isSameDay", "date1", "date2", "isMerchant", "isUserEligibleForMerchantPassbook", "getDateFromEpoch", "epoch", "getColorIntByKey", "setColorFilterInIntrinsicDrawable", "setColorFilterDarkHighEmphasis", "setColorFilterLightHighEmphasis", "PassCallbackListener", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PassbookAppUtils {
    public static final String CTA_LINK = "LINK";
    public static final String CTA_PRIMARY = "BUTTON_PRIMARY";
    public static final String CTA_SECONDARY = "BUTTON_SECONDARY";
    public static final String CTA_SUCCESS = "SUCCESS";
    private static final String DATE_FORMAT = "dd/MM/yyyy HH:mm:ss";
    public static final String KEY_IMAGE = "image";
    public static final String KEY_VALUE = "value";
    public static final String NODE_STATUS_FAILED = "FAILED";
    public static final String NODE_STATUS_PENDING = "PENDING";
    public static final String NODE_STATUS_SUCCESS = "SUCCESS";
    public static final String TYPE_CONTACT_INITIALS = "CONTACT_INITIALS";
    public static final String TYPE_CONTACT_NAME = "CONTACT_NAME";
    public static final String TYPE_KYC = "KYC";
    public static final String TYPE_KYC_IMAGE = "KYC_IMAGE";
    public static final String TYPE_KYC_INITIALS = "KYC_INITIALS";
    public static final String TYPE_PHONENUMBER = "PHONENUMBER";
    public static final String TYPE_STRING = "STRING";
    public static final String TYPE_URL = "URL";
    public static Dialog mProgressDialog;
    public static final PassbookAppUtils INSTANCE = new PassbookAppUtils();

    /* JADX INFO: renamed from: sdf$delegate, reason: from kotlin metadata */
    private static final Lazy sdf = LazyKt.lazy(new Function0() { // from class: l9.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PassbookAppUtils.sdf_delegate$lambda$0();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH {
        public final /* synthetic */ Function0 eszJ2B0a;

        public AAnYcst(Function0 function0) {
            this.eszJ2B0a = function0;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            String str;
            boolean z10 = false;
            if ((arrayList != null ? arrayList.size() : 0) > 0) {
                if (arrayList != null && (str = (String) arrayList.get(0)) != null && str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                    z10 = true;
                }
                if (z10) {
                    this.eszJ2B0a.invoke();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements B7.RFQ3AA8 {
        public final /* synthetic */ AppCompatImageView aXYSYCVY;
        public final /* synthetic */ LinearLayoutCompat eszJ2B0a;

        public LNd998w(LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView) {
            this.eszJ2B0a = linearLayoutCompat;
            this.aXYSYCVY = appCompatImageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            if (bitmap != null) {
                LinearLayoutCompat linearLayoutCompat = this.eszJ2B0a;
                AppCompatImageView appCompatImageView = this.aXYSYCVY;
                if (linearLayoutCompat != null) {
                    HPlog.dUI84(linearLayoutCompat, false, 1, null);
                }
                if (appCompatImageView != null) {
                    appCompatImageView.setImageBitmap(bitmap);
                }
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            LinearLayoutCompat linearLayoutCompat = this.eszJ2B0a;
            if (linearLayoutCompat != null) {
                HPlog.ivfTYNl(linearLayoutCompat);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ChatUserType.values().length];
            try {
                iArr[ChatUserType.CUSTOMER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatUserType.MERCHANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatUserType.VPA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatUserType.BANK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements DialogInterface.OnKeyListener {
        public final /* synthetic */ Function0 njNibPNp;

        public N1vNRFSd(Function0 function0) {
            this.njNibPNp = function0;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            if (i10 != 4 || keyEvent == null || keyEvent.isCanceled()) {
                return false;
            }
            PassbookAppUtils passbookAppUtils = PassbookAppUtils.INSTANCE;
            if (passbookAppUtils.getMProgressDialog() == null) {
                return true;
            }
            Dialog mProgressDialog = passbookAppUtils.getMProgressDialog();
            Boolean boolValueOf = mProgressDialog != null ? Boolean.valueOf(mProgressDialog.isShowing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue()) {
                return true;
            }
            this.njNibPNp.invoke();
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lcom/paytmbank/walletnew/passbook/utility/PassbookAppUtils$PassCallbackListener;", "", "onError", "", AddMoneyConstants.THIRD_PARTY_ERROR, "", "onSuccess", "data", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PassCallbackListener {
        void onError(String error);

        void onSuccess(String data);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlinx.coroutines.SFMiYa f3675b;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PassCallbackListener {
            public final /* synthetic */ kotlinx.coroutines.SFMiYa eszJ2B0a;

            public MY3jR(kotlinx.coroutines.SFMiYa sFMiYa) {
                this.eszJ2B0a = sFMiYa;
            }

            @Override // com.paytmbank.walletnew.passbook.utility.PassbookAppUtils.PassCallbackListener
            public void onError(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                try {
                    if (this.eszJ2B0a.isActive()) {
                        this.eszJ2B0a.resumeWith(Result.m429constructorimpl(null));
                    }
                } catch (Exception unused) {
                }
            }

            @Override // com.paytmbank.walletnew.passbook.utility.PassbookAppUtils.PassCallbackListener
            public void onSuccess(String data) {
                Intrinsics.checkNotNullParameter(data, "data");
                try {
                    if (!this.eszJ2B0a.yxejkub() && this.eszJ2B0a.isActive()) {
                        this.eszJ2B0a.resumeWith(Result.m429constructorimpl(data));
                    }
                } catch (Exception unused) {
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(kotlinx.coroutines.SFMiYa sFMiYa, Continuation continuation) {
            super(2, continuation);
            this.f3675b = sFMiYa;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new RFQ3AA8(this.f3675b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f3674a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PassbookHelper.getImplListener().getUserName(PassbookHelper.getImplListener().getApplicationContext(), new MY3jR(this.f3675b));
            return Unit.INSTANCE;
        }
    }

    private PassbookAppUtils() {
    }

    private final boolean checkDate(String date) {
        return date != null && new Regex("(0?[1-9]|[12][0-9]|3[01])\\/(0?[1-9]|1[0-2])\\/([0-9]{4})").matches(date);
    }

    public static /* synthetic */ String getAmount$default(PassbookAppUtils passbookAppUtils, String str, Context context, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return passbookAppUtils.getAmount(str, context, str2);
    }

    private final ChatUserType getChatChannelType(HashMap<String, String> map) {
        if (isChatChannelTypeCustomer(map)) {
            return ChatUserType.CUSTOMER;
        }
        if (isChatChannelTypeMerchant(map)) {
            return ChatUserType.MERCHANT;
        }
        if (isChatChannelTypeVPA(map)) {
            return ChatUserType.VPA;
        }
        if (isChatChannelTypeBank(map)) {
            return ChatUserType.BANK;
        }
        return null;
    }

    private final Date getEndOfDay(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        return calendar.getTime();
    }

    @JvmStatic
    public static final long getEpochFromTxnDate(String txnDate) {
        Long epochFromDate;
        List listSplit$default = txnDate != null ? StringsKt.split$default((CharSequence) txnDate, new String[]{" "}, false, 0, 6, (Object) null) : null;
        if (listSplit$default != null) {
            if (listSplit$default.size() == 1) {
                epochFromDate = INSTANCE.getEpochFromDate((String) listSplit$default.get(0), null);
            } else {
                epochFromDate = listSplit$default.size() > 1 ? INSTANCE.getEpochFromDate((String) listSplit$default.get(0), (String) listSplit$default.get(1)) : 0L;
            }
            if (epochFromDate != null) {
                return epochFromDate.longValue();
            }
        }
        return 0L;
    }

    private final SpannableStringBuilder getFormattedAmount(String strValue) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strValue);
        try {
            Typeface typefaceCreate = Typeface.create("sans-serif", 1);
            Typeface typefaceCreate2 = Typeface.create("sans-serif", 0);
            int length = strValue.length();
            String[] strArr = (String[]) StringsKt.split$default((CharSequence) strValue, new String[]{"."}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr != null && strArr.length != 0) {
                int length2 = strArr[0].length();
                if (strArr.length > 1) {
                    spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate), 0, length2, 34);
                    spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate2), length2, length, 34);
                    return spannableStringBuilder;
                }
                if (strArr.length == 0) {
                    return spannableStringBuilder;
                }
                spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate), 0, length, 34);
            }
        } catch (Exception unused) {
        }
        return spannableStringBuilder;
    }

    private final String getPaytmUserName() {
        if (PassbookHelper.getImplListener().getApplicationContext() == null) {
            return "";
        }
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        String strSupclA = Lx1jI.supclA(applicationContext);
        return (strSupclA == null || strSupclA.length() == 0) ? Lx1jI.jQ1un5PA(applicationContext) : strSupclA;
    }

    private final ArrayList<String> getSearchTextHintList(Context context) {
        List listSplit$default;
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM(CJRConstants.SEARCH_TEXT_HINT_LIST, "passbook_search_by_name");
            if (stringFromGTM != null && (listSplit$default = StringsKt.split$default((CharSequence) stringFromGTM, new String[]{","}, false, 0, 6, (Object) null)) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listSplit$default) {
                    String str = (String) obj;
                    if (str != null && str.length() != 0) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    int identifier = context.getResources().getIdentifier(StringsKt.trim((CharSequence) it2.next()).toString(), "string", context.getPackageName());
                    if (identifier > 0) {
                        arrayList.add(context.getString(identifier));
                    }
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    private final Uri getUriFromBitMap(Context context, Bitmap cacheBmp) throws IOException {
        File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), context.getString(KOcix7AQ.wallet_passbook_title) + System.currentTimeMillis() + ".png");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        cacheBmp.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
        fileOutputStream.close();
        return FileProvider.oZ7qYn(context, PassbookHelper.getImplListener().getApplicationId() + ".provider", file);
    }

    private final Uri getUriFromBitMapInQAndAbove(Context appContext, Bitmap bitmap) throws IOException {
        String str = appContext.getString(KOcix7AQ.wallet_passbook_title) + System.currentTimeMillis() + ".png";
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "image/png");
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        contentValues.put("is_pending", (Integer) 1);
        ContentResolver contentResolver = appContext.getContentResolver();
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        OutputStream outputStreamOpenOutputStream = uriInsert != null ? contentResolver.openOutputStream(uriInsert) : null;
        if (outputStreamOpenOutputStream != null) {
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, outputStreamOpenOutputStream);
                CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, th2);
                    throw th3;
                }
            }
        }
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.flush();
        }
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.close();
        }
        contentValues.clear();
        contentValues.put("is_pending", (Integer) 0);
        if (uriInsert != null) {
            contentResolver.update(uriInsert, contentValues, null, null);
        }
        return uriInsert;
    }

    @JvmStatic
    public static final Uri getUriFromBitmapLegacyOrQ(Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return isVersionQAndAbove() ? INSTANCE.getUriFromBitMapInQAndAbove(context, bitmap) : INSTANCE.getUriFromBitMap(context, bitmap);
    }

    private final boolean isChatChannelTypeBank(HashMap<String, String> map) {
        String orDefault;
        String orDefault2;
        String orDefault3;
        String orDefault4;
        return (!Intrinsics.areEqual(SDKConstants.TYPE_BANK, map.get("type")) || (orDefault = map.getOrDefault("identifier", null)) == null || orDefault.length() == 0 || (orDefault2 = map.getOrDefault(Constants.EVENTS_BANK_NAME, null)) == null || orDefault2.length() == 0 || (orDefault3 = map.getOrDefault(HicDZW.KEY_ACC_REF_ID, null)) == null || orDefault3.length() == 0 || (orDefault4 = map.getOrDefault("maskedAccNo", null)) == null || orDefault4.length() == 0) ? false : true;
    }

    private final boolean isChatChannelTypeCustomer(HashMap<String, String> map) {
        String orDefault;
        return (!Intrinsics.areEqual("CUSTOMER", map.get("type")) || (orDefault = map.getOrDefault("identifier", null)) == null || orDefault.length() == 0) ? false : true;
    }

    private final boolean isChatChannelTypeMerchant(HashMap<String, String> map) {
        String orDefault;
        String orDefault2;
        return (!Intrinsics.areEqual("MERCHANT", map.get("type")) || (orDefault = map.getOrDefault("identifier", null)) == null || orDefault.length() == 0 || (orDefault2 = map.getOrDefault("name", null)) == null || orDefault2.length() == 0) ? false : true;
    }

    private final boolean isChatChannelTypeVPA(HashMap<String, String> map) {
        String orDefault;
        String orDefault2;
        String orDefault3;
        return ((!Intrinsics.areEqual("VPA", map.get("type")) && !Intrinsics.areEqual("VPAM", map.get("type"))) || (orDefault = map.getOrDefault("identifier", null)) == null || orDefault.length() == 0 || (orDefault2 = map.getOrDefault("vpa", null)) == null || orDefault2.length() == 0 || (orDefault3 = map.getOrDefault(HicDZW.KEY_TXN_CATEGORY, null)) == null || orDefault3.length() == 0) ? false : true;
    }

    private final boolean isSameDay(Date date1, Date date2) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date1);
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    @JvmStatic
    public static final boolean isVersionQAndAbove() {
        return Build.VERSION.SDK_INT >= 29;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleDateFormat sdf_delegate$lambda$0() {
        return new SimpleDateFormat(DATE_FORMAT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setColorFilterDarkHighEmphasis$lambda$34(ImageView imageView) {
        imageView.setColorFilter(imageView.getContext().getColor(GOEop.icon_dark_high_emphasis), PorterDuff.Mode.SRC_IN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setColorFilterLightHighEmphasis$lambda$35(ImageView imageView) {
        imageView.setColorFilter(imageView.getContext().getColor(GOEop.white), PorterDuff.Mode.SRC_IN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setColorFilterLink$lambda$15(ImageView imageView) {
        imageView.setColorFilter(imageView.getContext().getColor(GOEop.icon_link), PorterDuff.Mode.SRC_IN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLastWordAlongWithIcon$lambda$20(TextView textView, Bitmap bitmap, int i10, int i11, float f10, ClickableSpan clickableSpan) {
        int lineCount = textView.getLineCount();
        Layout layout = textView.getLayout();
        if (lineCount > 1) {
            CharSequence text = textView.getText();
            int i12 = lineCount - 1;
            int lineStart = layout.getLineStart(i12);
            int lineEnd = layout.getLineEnd(i12);
            CharSequence text2 = textView.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) text2.subSequence(lineStart, lineEnd).toString()).toString(), new String[]{" "}, false, 0, 6, (Object) null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (listSplit$default.size() == 1) {
                Intrinsics.checkNotNull(text);
                List listSplit$default2 = StringsKt.split$default(StringsKt.trim(text), new String[]{" "}, false, 0, 6, (Object) null);
                int size = listSplit$default2.size();
                for (int i13 = 0; i13 < size; i13++) {
                    if (i13 == listSplit$default2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ("\n" + listSplit$default2.get(i13)));
                    } else {
                        spannableStringBuilder.append((CharSequence) (listSplit$default2.get(i13) + " "));
                    }
                }
                setImageAfterText$default(INSTANCE, textView, spannableStringBuilder, bitmap, i10, i11, false, false, f10, null, clickableSpan, 128, null);
            }
        }
        HPlog.dUI84(textView, false, 1, null);
    }

    public final void changeStatusBarColor(Window mWindow) {
        Intrinsics.checkNotNullParameter(mWindow, "mWindow");
        View decorView = mWindow.getDecorView();
        mWindow.addFlags(Integer.MIN_VALUE);
        if (decorView != null) {
            decorView.setSystemUiVisibility(8192);
        }
        mWindow.setStatusBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(mWindow.getContext(), GOEop.white));
    }

    public final void checkStoragePermission(Activity activity, Function0<Unit> executeRunnable) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(executeRunnable, "executeRunnable");
        if (isVersionQAndAbove()) {
            executeRunnable.invoke();
        } else {
            VVpVRy.osx7Pl0E(activity, "android.permission.WRITE_EXTERNAL_STORAGE", VVpVRy.MY3jR.FILE, "Passbook", activity.getLocalClassName(), "", new AAnYcst(executeRunnable));
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    public final String convertAmountIntoWords(Context context, String amount) {
        String strReplace$default;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (amount != null && (strReplace$default = StringsKt.replace$default(amount, ",", "", false, 4, (Object) null)) != null) {
            String str2 = null;
            if (strReplace$default.length() <= 0) {
                strReplace$default = null;
            }
            if (strReplace$default != null) {
                if (!HPlog.qLLw0g(strReplace$default)) {
                    str = "";
                } else if (new BigDecimal(strReplace$default).compareTo(BigDecimal.valueOf(0L)) == 0) {
                    String strRupeePrefix = INSTANCE.rupeePrefix(new BigDecimal(strReplace$default), context);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String string = context.getString(KOcix7AQ.wallet_passbook_amount_in_words);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str3 = String.format(string, Arrays.copyOf(new Object[]{"Zero"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    str = strRupeePrefix + str3;
                } else {
                    Double doubleOrNull = StringsKt.toDoubleOrNull(strReplace$default);
                    if (doubleOrNull == null || doubleOrNull.toString() == null) {
                        str = "";
                    } else {
                        BigDecimal scale = new BigDecimal(strReplace$default).setScale(2, RoundingMode.DOWN);
                        if ((scale.compareTo(BigDecimal.valueOf(0.0d)) != 0 ? scale : null) != null) {
                            PassbookAppUtils passbookAppUtils = INSTANCE;
                            Intrinsics.checkNotNull(scale);
                            String strRupeePrefix2 = passbookAppUtils.rupeePrefix(scale, context);
                            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                            String string2 = context.getString(KOcix7AQ.wallet_passbook_amount_in_words);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            QeEV5ji qeEV5ji = QeEV5ji.eszJ2B0a;
                            String string3 = scale.toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            String str4 = String.format(string2, Arrays.copyOf(new Object[]{qeEV5ji.aXYSYCVY(string3)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                            str2 = strRupeePrefix2 + str4;
                        }
                        if (str2 == null) {
                            str = "";
                        } else {
                            str = str2;
                        }
                    }
                }
                if (str != null) {
                    return str;
                }
            }
        }
        return "";
    }

    public final void copyDataToClipboard(Context context, String textToCopy, String messageToShow) {
        if (context == null || textToCopy == null || messageToShow == null) {
            return;
        }
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        ClipData clipDataNewPlainText = ClipData.newPlainText("label", textToCopy);
        if (clipDataNewPlainText == null) {
            return;
        }
        try {
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
        } catch (SecurityException e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        HPlog.zDWsfFRp(context, messageToShow);
    }

    public final Map<String, String> createKeyValuePairsForDeeplinkQueryParameters(String deeplinkQuery) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (deeplinkQuery != null) {
            Iterator it2 = StringsKt.split$default((CharSequence) deeplinkQuery, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
            while (it2.hasNext()) {
                List listSplit$default = StringsKt.split$default((CharSequence) it2.next(), new String[]{SFMiYa.EQUAL_TO}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2) {
                    linkedHashMap.put((String) listSplit$default.get(0), (String) listSplit$default.get(1));
                }
            }
        }
        return linkedHashMap;
    }

    public final SpannableStringBuilder getAmount(String amount, Context context) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!HPlog.qLLw0g(amount)) {
            return new SpannableStringBuilder(amount);
        }
        String string = context.getString(KOcix7AQ.wallet_passbook_pass_rupee, HPlog.mTWLV(Double.parseDouble(amount)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return getFormattedAmount(string);
    }

    public final String getAppLanguage() {
        return BgOcqi.eLbhX59K(PassbookHelper.getImplListener().getApplicationContext());
    }

    public final Bitmap getBitmapFromContactPhotoURI(Context context, Uri photoURI) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (photoURI == null) {
            return null;
        }
        try {
            return BitmapFactory.decodeStream(context.getContentResolver().openInputStream(photoURI));
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    public final Bitmap getBitmapFromVectorDrawable(Context context, int drawableId) {
        Drawable drawableOsx7Pl0E;
        if (context == null || (drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, drawableId)) == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableOsx7Pl0E.getIntrinsicWidth(), drawableOsx7Pl0E.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableOsx7Pl0E.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableOsx7Pl0E.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final int getButtonStyle(String type) {
        if (type != null) {
            int iHashCode = type.hashCode();
            if (iHashCode != 2336762) {
                if (iHashCode != 35654101) {
                    if (iHashCode == 928497799 && type.equals(CTA_SECONDARY)) {
                        return G3aFYR0.WalletPbCTASecondaryBgStyle;
                    }
                } else if (type.equals(CTA_PRIMARY)) {
                    return G3aFYR0.WalletPbCTAPrimaryBgStyle;
                }
            } else if (type.equals("LINK")) {
                return G3aFYR0.WalletPbCTALinkBgStyle;
            }
        }
        return G3aFYR0.WalletPbCTAPrimaryBgStyle;
    }

    public final String getColorHexByKey(String key) {
        return "#####";
    }

    public final int getColorInt(int color) {
        if (PassbookHelper.getImplListener().getApplicationContext() == null) {
            return 0;
        }
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        return fc6oya3h.RFQ3AA8.eLbhX59K(applicationContext, color);
    }

    public final int getColorIntByKey(String key) {
        return -1;
    }

    public final SimpleDateFormat getDateFormat(String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        if (PassbookHelper.getImplListener().getApplicationContext() == null) {
            return null;
        }
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        BgOcqi.qLLw0g(applicationContext, BgOcqi.eLbhX59K(applicationContext));
        return new SimpleDateFormat(pattern, new Locale(BgOcqi.eszJ2B0a()));
    }

    public final String getDateFromEpoch(String epoch) {
        Intrinsics.checkNotNullParameter(epoch, "epoch");
        try {
            return new SimpleDateFormat("dd/MM/yyyy").format(Long.valueOf(Long.parseLong(epoch)));
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10.fillInStackTrace());
            return "";
        }
    }

    public final Pair<Integer, Integer> getDeviceWidthAndHeight() {
        return new Pair<>(Integer.valueOf(Resources.getSystem().getDisplayMetrics().widthPixels), Integer.valueOf(Resources.getSystem().getDisplayMetrics().heightPixels));
    }

    public final Long getEpochFromDate(String dateValue, String timeValue) {
        Date date;
        Intrinsics.checkNotNullParameter(dateValue, "dateValue");
        if (timeValue != null) {
            try {
                if (timeValue.length() == 0) {
                    date = new SimpleDateFormat("yyyy-MM-dd").parse(dateValue);
                } else {
                    date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateValue + " " + timeValue);
                }
            } catch (Exception unused) {
                return 0L;
            }
        } else {
            date = new SimpleDateFormat("yyyy-MM-dd").parse(dateValue);
        }
        if (date != null) {
            return Long.valueOf(date.getTime());
        }
        return null;
    }

    public final JSONObject getJsonFromString(byte[] it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        try {
            return new JSONObject(new String(it2, Charsets.UTF_8));
        } catch (JSONException unused) {
            return null;
        }
    }

    public final String getLastUpdatedTime(long lastTime) {
        return "Last Updated " + ((Object) DateUtils.getRelativeTimeSpanString(lastTime, System.currentTimeMillis(), 1000L, 262144));
    }

    public final Dialog getMProgressDialog() {
        Dialog dialog = mProgressDialog;
        if (dialog != null) {
            return dialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mProgressDialog");
        return null;
    }

    public final String getResourceString(int resId, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        if (applicationContext != null) {
            return applicationContext.getString(resId, text);
        }
        return null;
    }

    public final SimpleDateFormat getSdf() {
        return (SimpleDateFormat) sdf.getValue();
    }

    public final int getStatusIcon(String status) {
        if (status != null) {
            int iHashCode = status.hashCode();
            if (iHashCode != -1149187101) {
                if (iHashCode != 35394935) {
                    if (iHashCode == 2066319421 && status.equals("FAILED")) {
                        return VxC6IxVA.wallet_failed_themed;
                    }
                } else if (status.equals("PENDING")) {
                    return VxC6IxVA.wallet_pb_status_pending_v2;
                }
            } else if (status.equals("SUCCESS")) {
                return VxC6IxVA.wallet_success_themed;
            }
        }
        return VxC6IxVA.wallet_pb_status_pending_v2;
    }

    public final String getStringFromGTMWithDefaultValue(String key, String defaultValue) {
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM(key, defaultValue);
        return TextUtils.isEmpty(stringFromGTM) ? defaultValue : stringFromGTM;
    }

    public final long getTimestampFromDateString(String strDate) {
        try {
            return getSdf().parse(strDate).getTime();
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    public final Object getUserName(Continuation<? super String> continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(vI3TfJlk, null), 3, null);
        } catch (Exception unused) {
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final String getValueOrFallback(String value, String fallbackString) {
        return (value == null || value.length() == 0) ? fallbackString : value;
    }

    public final void hideCancelableProgressDialog() {
        Dialog mProgressDialog2;
        try {
            if (mProgressDialog != null) {
                Dialog mProgressDialog3 = getMProgressDialog();
                Intrinsics.checkNotNull(mProgressDialog3);
                if (!mProgressDialog3.isShowing() || (mProgressDialog2 = getMProgressDialog()) == null) {
                    return;
                }
                mProgressDialog2.dismiss();
            }
        } catch (Exception unused) {
        }
    }

    public final <T> boolean isEqual(List<? extends T> first, List<? extends T> second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first.size() != second.size()) {
            return false;
        }
        List<Pair> listZip = CollectionsKt.zip(first, second);
        if ((listZip instanceof Collection) && listZip.isEmpty()) {
            return true;
        }
        for (Pair pair : listZip) {
            if (!Intrinsics.areEqual(pair.component1(), pair.component2())) {
                return false;
            }
        }
        return true;
    }

    public final boolean isInternetAvailableWithDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (HPlog.yxejkub(context)) {
            return true;
        }
        Lx1jI.vX83xAS8(context, context.getString(KOcix7AQ.wallet_passbook_no_connection), context.getString(KOcix7AQ.no_internet_body));
        return false;
    }

    public final boolean isLocationPermissionAllowed(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final boolean isMerchant(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
            return aZpXlk8.osx7Pl0E(context.getApplicationContext(), SFMiYa.IS_MERCHANT_USER, false, true) || aZpXlk8.osx7Pl0E(context.getApplicationContext(), SFMiYa.IS_RESELLER_USER, false, true);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean isTodayOrYesterday(long dateInMillis) {
        Date date = new Date(dateInMillis);
        Calendar calendar = Calendar.getInstance();
        Date time = calendar.getTime();
        calendar.add(6, -1);
        Date time2 = calendar.getTime();
        Intrinsics.checkNotNull(time);
        if (isSameDay(date, time)) {
            return true;
        }
        Intrinsics.checkNotNull(time2);
        return isSameDay(date, time2);
    }

    public final boolean isUrlOrDeepLink(String url) {
        if (TextUtils.isEmpty(url)) {
            return false;
        }
        Intrinsics.checkNotNull(url);
        return StringsKt.startsWith$default(url, "paytmmp://", false, 2, (Object) null) || StringsKt.startsWith$default(url, "http", false, 2, (Object) null) || StringsKt.startsWith$default(url, "www", false, 2, (Object) null);
    }

    public final boolean isUserEligible(String userId) {
        return (userId == null || userId.length() == 0 || Long.parseLong(userId) % ((long) 100) >= ((long) NaInibRC.rjljd6i().mTWLV())) ? false : true;
    }

    public final boolean isUserEligibleForMerchantPassbook(String userId) {
        return (userId == null || userId.length() == 0 || Long.parseLong(userId) % ((long) 100) >= ((long) NaInibRC.rjljd6i().uYRSwDm())) ? false : true;
    }

    public final boolean isValidCTA(String deepLink) {
        return !(deepLink == null || deepLink.length() == 0);
    }

    public final boolean isValidDate(String date) {
        try {
            getSdf().setLenient(false);
            SimpleDateFormat sdf2 = getSdf();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(date);
            sb2.append(" 00:00:00.000 Z");
            return (date == null || date.length() == 0 || !checkDate(date) || sdf2.parse(sb2.toString()) == null) ? false : true;
        } catch (Exception unused) {
        }
    }

    public final boolean isValidUrl(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        try {
            return URLUtil.isValidUrl(urlString) && Patterns.WEB_URL.matcher(urlString).matches();
        } catch (Exception unused) {
        }
    }

    public final void loadFooterPoweredByLogoUrl(Context context, String imageUrl, LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), imageUrl, null, 2, null).aXYSYCVY().gbFHS2(null, new LNd998w(linearLayoutCompat, appCompatImageView));
    }

    public final String rupeePrefix(BigDecimal bigDecimal, Context context) {
        Intrinsics.checkNotNullParameter(bigDecimal, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (bigDecimal.compareTo(BigDecimal.valueOf(0L)) == 0) {
            String string = context.getString(KOcix7AQ.wallet_passbook_word_rupee);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (bigDecimal.compareTo(BigDecimal.valueOf(-0.99d)) >= 0 && bigDecimal.compareTo(BigDecimal.valueOf(0.99d)) <= 0) {
            return "";
        }
        if (bigDecimal.compareTo(BigDecimal.valueOf(-1.0d)) == 0 || bigDecimal.compareTo(BigDecimal.valueOf(1.0d)) == 0) {
            String string2 = context.getString(KOcix7AQ.wallet_passbook_word_rupee);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = context.getString(KOcix7AQ.wallet_passbook_word_rupees);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public final void setCTABg(TextView cta, String ctaType) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        if (Intrinsics.areEqual(ctaType, "LINK")) {
            cta.setBackground(null);
            cta.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(cta.getContext(), GOEop.wallet_color_00bcf1));
        } else if (Intrinsics.areEqual(ctaType, CTA_SECONDARY)) {
            cta.setBackground(epklhjf.MY3jR.aXYSYCVY(cta.getContext(), VxC6IxVA.wallet_bg_mt_secondary_btn));
            cta.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(cta.getContext(), GOEop.wallet_color_00bcf1));
        } else {
            cta.setBackground(epklhjf.MY3jR.aXYSYCVY(cta.getContext(), VxC6IxVA.wallet_bg_mt_primary_btn));
            cta.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(cta.getContext(), GOEop.white));
        }
    }

    public final void setColorFilterDarkHighEmphasis(final ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.post(new Runnable() { // from class: l9.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                PassbookAppUtils.setColorFilterDarkHighEmphasis$lambda$34(imageView);
            }
        });
    }

    public final void setColorFilterInIntrinsicDrawable(TextView textView, int i10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        for (Drawable drawable : textView.getCompoundDrawables()) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(textView.getContext().getColor(i10), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public final void setColorFilterLightHighEmphasis(final ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.post(new Runnable() { // from class: l9.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                PassbookAppUtils.setColorFilterLightHighEmphasis$lambda$35(imageView);
            }
        });
    }

    public final void setColorFilterLink(final ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.post(new Runnable() { // from class: l9.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                PassbookAppUtils.setColorFilterLink$lambda$15(imageView);
            }
        });
    }

    public final void setImageAfterAmountText(TextView textView, SpannableStringBuilder amountText, Bitmap bitmap, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(amountText, "amountText");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        amountText.append("  ");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getResources(), bitmap);
        bitmapDrawable.setBounds(0, 0, i10, i10);
        amountText.setSpan(new JmDWKvbs(bitmapDrawable, textView, z10, false, 0.0f, 24, null), amountText.length() - 1, amountText.length(), 34);
        textView.setText(amountText);
    }

    public final void setImageAfterText(TextView textView, SpannableStringBuilder builder, Bitmap bitmap, int i10, int i11, boolean z10, boolean z11, float f10, String textAndImageSpacing) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(textAndImageSpacing, "textAndImageSpacing");
        builder.append((CharSequence) textAndImageSpacing);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getResources(), bitmap);
        bitmapDrawable.setBounds(0, 0, i10, i11);
        builder.setSpan(new JmDWKvbs(bitmapDrawable, textView, z10, z11, f10), builder.length() - 1, builder.length(), 34);
        textView.setText(builder);
    }

    public final Object setImageAfterTextSuspendable(TextView textView, SpannableStringBuilder spannableStringBuilder, Bitmap bitmap, int i10, int i11, boolean z10, boolean z11, float f10, String str, Continuation<? super SpannableStringBuilder> continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        spannableStringBuilder.append((CharSequence) str);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getResources(), bitmap);
        bitmapDrawable.setBounds(0, 0, i10, i11);
        spannableStringBuilder.setSpan(new JmDWKvbs(bitmapDrawable, textView, z10, z11, f10), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 34);
        if (vI3TfJlk.isActive()) {
            vI3TfJlk.resumeWith(Result.m429constructorimpl(spannableStringBuilder));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final void setLastWordAlongWithIcon(final TextView textView, final Bitmap it2, final int i10, final int i11, final float f10, final ClickableSpan clickableSpan) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(it2, "it");
        HPlog.uYRSwDm(textView);
        textView.post(new Runnable() { // from class: l9.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                PassbookAppUtils.setLastWordAlongWithIcon$lambda$20(textView, it2, i10, i11, f10, clickableSpan);
            }
        });
    }

    public final void setMProgressDialog(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "<set-?>");
        mProgressDialog = dialog;
    }

    public final void setTrimmedText(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str != null) {
            HPlog.dUI84(textView, false, 1, null);
            textView.setText(StringsKt.trim((CharSequence) str).toString());
            textView.setContentDescription(XFqk1.eszJ2B0a.eszJ2B0a(str));
        }
    }

    public final void shareScreenImage(Context mContext, Uri uri, String text, int subjectValue, String title) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(title, "title");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.SUBJECT", subjectValue);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.putExtra("android.intent.extra.TEXT", text);
        Intent intentCreateChooser = Intent.createChooser(intent, title);
        if (intentCreateChooser.resolveActivity(mContext.getPackageManager()) != null) {
            mContext.startActivity(intentCreateChooser);
        } else {
            Toast.makeText(mContext, mContext.getString(KOcix7AQ.wallet_passbook_no_app_found), 1).show();
        }
    }

    public final void showAll(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            HPlog.dUI84(view, false, 1, null);
        }
    }

    public final void showCancelableProgressDialog(Context context, Function0<Unit> callback) {
        Dialog mProgressDialog2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            Dialog dialogYTRok27e = XrElQq.rtsRj.yTRok27e((Activity) context);
            Intrinsics.checkNotNull(dialogYTRok27e);
            setMProgressDialog(dialogYTRok27e);
            if (mProgressDialog != null && !getMProgressDialog().isShowing() && (mProgressDialog2 = getMProgressDialog()) != null) {
                mProgressDialog2.show();
            }
            Dialog mProgressDialog3 = getMProgressDialog();
            if (mProgressDialog3 != null) {
                mProgressDialog3.setOnKeyListener(new N1vNRFSd(callback));
            }
        } catch (Exception unused) {
        }
    }

    public final Bitmap viewToBitmap(View view, int width, int height) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = bitmapCreateBitmap != null ? new Canvas(bitmapCreateBitmap) : null;
        Intrinsics.checkNotNull(canvas);
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final ChatPayeeUser getChatUser(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (!map.containsKey("type")) {
            return null;
        }
        try {
            ChatUserType chatChannelType = getChatChannelType(map);
            int i10 = chatChannelType == null ? -1 : MY3jR.eszJ2B0a[chatChannelType.ordinal()];
            String str = "";
            if (i10 == 1) {
                String str2 = map.get("identifier");
                if (str2 != null) {
                    str = str2;
                }
                return new CustomerChatPayeeUser(str, map.get("name"), map.get("mobileNo"), map.get("displayName"), map.get("displayPicture"));
            }
            if (i10 == 2) {
                String str3 = map.get("identifier");
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = map.get("name");
                if (str4 != null) {
                    str = str4;
                }
                return new MerchantChatPayeeUser(str3, str, map.get("displayName"), map.get("displayPicture"));
            }
            String str5 = lqJkkIVotwJU.iDVUqVDkbgkpA;
            if (i10 != 3) {
                if (i10 != 4) {
                    return null;
                }
                String str6 = map.get("identifier");
                String str7 = str6 == null ? "" : str6;
                String str8 = map.get(str5);
                String str9 = str8 == null ? "" : str8;
                String str10 = map.get(HicDZW.KEY_ACC_REF_ID);
                String str11 = str10 == null ? "" : str10;
                String str12 = map.get("maskedAccNo");
                return new BankChatPayeeUser(str7, str9, str11, str12 == null ? "" : str12, map.get("name"), map.get("mobileNo"), map.get("bankLogoUrl"), map.get("ifsc"), map.get("displayName"), map.get("displayPicture"));
            }
            String str13 = map.get("identifier");
            String str14 = str13 == null ? "" : str13;
            String str15 = map.get("vpa");
            if (str15 == null) {
                str15 = "";
            }
            String str16 = map.get(HicDZW.KEY_TXN_CATEGORY);
            if (str16 != null) {
                str = str16;
            }
            String str17 = map.get("name");
            String str18 = map.get("mid");
            String str19 = map.get(str5);
            String str20 = map.get("isVerifiedMerchant");
            return new VpaChatPayeeUser(str14, str15, str, str17, str18, str19, str20 != null ? Boolean.valueOf(str20.equals("true")) : null, map.get("displayName"), map.get("displayPicture"));
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    public final String getResourceString(int resId) {
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        if (applicationContext != null) {
            return applicationContext.getString(resId);
        }
        return null;
    }

    public static /* synthetic */ void setImageAfterText$default(PassbookAppUtils passbookAppUtils, TextView textView, SpannableStringBuilder spannableStringBuilder, Bitmap bitmap, int i10, int i11, boolean z10, boolean z11, float f10, String str, ClickableSpan clickableSpan, int i12, Object obj) {
        passbookAppUtils.setImageAfterText(textView, spannableStringBuilder, bitmap, i10, i11, z10, (i12 & 32) != 0 ? true : z11, (i12 & 64) != 0 ? 2.0f : f10, (i12 & 128) != 0 ? "  " : str, (i12 & 256) != 0 ? null : clickableSpan);
    }

    public final String getAmount(String str, Context context, String str2) {
        String strQ1ORKN;
        String str3;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Double doubleOrNull = StringsKt.toDoubleOrNull(str);
        if (doubleOrNull != null && (strQ1ORKN = HPlog.q1ORKN(doubleOrNull.doubleValue())) != null) {
            if (str2 != null && str2.length() != 0) {
                str3 = str2 + strQ1ORKN;
            } else if (context != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = context.getString(KOcix7AQ.wallet_passbook_currency_conversion_rupee_symbol);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                str3 = String.format(string, Arrays.copyOf(new Object[]{strQ1ORKN}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            } else {
                str3 = str;
            }
            if (str3 != null) {
                return str3;
            }
        }
        return str;
    }

    public final void setImageAfterText(TextView textView, SpannableStringBuilder builder, Bitmap bitmap, int i10, int i11, boolean z10, boolean z11, float f10, String textAndImageSpacing, ClickableSpan clickableSpan) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(textAndImageSpacing, "textAndImageSpacing");
        builder.append((CharSequence) textAndImageSpacing);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getResources(), bitmap);
        bitmapDrawable.setBounds(0, 0, i10, i11);
        builder.setSpan(new JmDWKvbs(bitmapDrawable, textView, z10, z11, f10), builder.length() - 1, builder.length(), 33);
        if (clickableSpan != null) {
            builder.setSpan(clickableSpan, builder.length() - 1, builder.length(), 33);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        textView.setText(builder);
    }
}

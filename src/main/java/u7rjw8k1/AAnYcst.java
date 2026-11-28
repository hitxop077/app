package u7rjw8k1;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002 !B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\f\u001a\u00020\u00022\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038G¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lu7rjw8k1/AAnYcst;", "Lu7rjw8k1/HUwff;", "Lu7rjw8k1/AAnYcst$AAnYcst;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "rJCQt16", "()Lu7rjw8k1/AAnYcst$AAnYcst;", "", "yxejkub", "()Z", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "Lu7rjw8k1/FtRxP0tp;", "navOptions", "Lu7rjw8k1/HUwff$MY3jR;", "navigatorExtras", "Lu7rjw8k1/B7egvu;", "rtsRj", "(Lu7rjw8k1/AAnYcst$AAnYcst;Landroid/os/Bundle;Lu7rjw8k1/FtRxP0tp;Lu7rjw8k1/HUwff$MY3jR;)Lu7rjw8k1/B7egvu;", "zDWsfFRp", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/app/Activity;", "ivfTYNl", "Landroid/app/Activity;", "hostActivity", "osx7Pl0E", "AAnYcst", "MY3jR", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@HUwff.AAnYcst("activity")
public class AAnYcst extends HUwff {

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final Activity hostActivity;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: u7rjw8k1.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2277AAnYcst extends B7egvu {
        public String dNE3s;
        public Intent pz7TsV;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2277AAnYcst(HUwff activityNavigator) {
            super(activityNavigator);
            Intrinsics.checkNotNullParameter(activityNavigator, "activityNavigator");
        }

        public final Intent akPTh9t() {
            return this.pz7TsV;
        }

        public final C2277AAnYcst baBvqf(Uri uri) {
            if (this.pz7TsV == null) {
                this.pz7TsV = new Intent();
            }
            Intent intent = this.pz7TsV;
            Intrinsics.checkNotNull(intent);
            intent.setData(uri);
            return this;
        }

        public final String bzHsCEa() {
            Intent intent = this.pz7TsV;
            if (intent != null) {
                return intent.getAction();
            }
            return null;
        }

        public final C2277AAnYcst dhljW(String str) {
            if (this.pz7TsV == null) {
                this.pz7TsV = new Intent();
            }
            Intent intent = this.pz7TsV;
            Intrinsics.checkNotNull(intent);
            intent.setAction(str);
            return this;
        }

        @Override // u7rjw8k1.B7egvu
        public boolean equals(Object obj) {
            boolean zFilterEquals;
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof C2277AAnYcst) && super.equals(obj)) {
                Intent intent = this.pz7TsV;
                if (intent != null) {
                    zFilterEquals = intent.filterEquals(((C2277AAnYcst) obj).pz7TsV);
                } else {
                    zFilterEquals = ((C2277AAnYcst) obj).pz7TsV == null;
                }
                if (zFilterEquals && Intrinsics.areEqual(this.dNE3s, ((C2277AAnYcst) obj).dNE3s)) {
                    return true;
                }
            }
            return false;
        }

        @Override // u7rjw8k1.B7egvu
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            Intent intent = this.pz7TsV;
            int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.dNE3s;
            return iFilterHashCode + (str != null ? str.hashCode() : 0);
        }

        public final ComponentName kOOHmYh() {
            Intent intent = this.pz7TsV;
            if (intent != null) {
                return intent.getComponent();
            }
            return null;
        }

        public final C2277AAnYcst oFBLnx7(String str) {
            if (this.pz7TsV == null) {
                this.pz7TsV = new Intent();
            }
            Intent intent = this.pz7TsV;
            Intrinsics.checkNotNull(intent);
            intent.setPackage(str);
            return this;
        }

        public final String oqgjooY(Context context, String str) {
            if (str == null) {
                return null;
            }
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            return StringsKt.replace$default(str, "${applicationId}", packageName, false, 4, (Object) null);
        }

        public final C2277AAnYcst pXVfQS(ComponentName componentName) {
            if (this.pz7TsV == null) {
                this.pz7TsV = new Intent();
            }
            Intent intent = this.pz7TsV;
            Intrinsics.checkNotNull(intent);
            intent.setComponent(componentName);
            return this;
        }

        @Override // u7rjw8k1.B7egvu
        public void sgXstV(Context context, AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            super.sgXstV(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, IDClkQ0.ActivityNavigator);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
            oFBLnx7(oqgjooY(context, typedArrayObtainAttributes.getString(IDClkQ0.ActivityNavigator_targetPackage)));
            String string = typedArrayObtainAttributes.getString(IDClkQ0.ActivityNavigator_android_name);
            if (string != null) {
                if (string.charAt(0) == '.') {
                    string = context.getPackageName() + string;
                }
                pXVfQS(new ComponentName(context, string));
            }
            dhljW(typedArrayObtainAttributes.getString(IDClkQ0.ActivityNavigator_action));
            String strOqgjooY = oqgjooY(context, typedArrayObtainAttributes.getString(IDClkQ0.ActivityNavigator_data));
            if (strOqgjooY != null) {
                baBvqf(Uri.parse(strOqgjooY));
            }
            zlPyDfl(oqgjooY(context, typedArrayObtainAttributes.getString(IDClkQ0.ActivityNavigator_dataPattern)));
            typedArrayObtainAttributes.recycle();
        }

        @Override // u7rjw8k1.B7egvu
        public String toString() {
            ComponentName componentNameKOOHmYh = kOOHmYh();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            if (componentNameKOOHmYh != null) {
                sb2.append(" class=");
                sb2.append(componentNameKOOHmYh.getClassName());
            } else {
                String strBzHsCEa = bzHsCEa();
                if (strBzHsCEa != null) {
                    sb2.append(" action=");
                    sb2.append(strBzHsCEa);
                }
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final String wZvYQ() {
            return this.dNE3s;
        }

        @Override // u7rjw8k1.B7egvu
        public boolean yiLiUsMh() {
            return false;
        }

        public final C2277AAnYcst zlPyDfl(String str) {
            this.dNE3s = str;
            return this;
        }
    }

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        for (Object obj : SequencesKt.generateSequence(context, (Function1<? super Context, ? extends Context>) new Function1() { // from class: u7rjw8k1.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return AAnYcst.jAM6dcNA((Context) obj2);
            }
        })) {
            if (((Context) obj) instanceof Activity) {
                this.hostActivity = (Activity) obj;
            }
        }
        obj = null;
        this.hostActivity = (Activity) obj;
    }

    public static final Context jAM6dcNA(Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof ContextWrapper) {
            return ((ContextWrapper) it2).getBaseContext();
        }
        return null;
    }

    @Override // u7rjw8k1.HUwff
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public C2277AAnYcst eLbhX59K() {
        return new C2277AAnYcst(this);
    }

    @Override // u7rjw8k1.HUwff
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public B7egvu osx7Pl0E(C2277AAnYcst destination, Bundle args, FtRxP0tp navOptions, HUwff.MY3jR navigatorExtras) {
        Intent intent;
        int intExtra;
        String strEncode;
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (destination.akPTh9t() == null) {
            throw new IllegalStateException(("Destination " + destination.eImdmIyv() + " does not have an Intent set.").toString());
        }
        Intent intent2 = new Intent(destination.akPTh9t());
        if (args != null) {
            intent2.putExtras(args);
            String strWZvYQ = destination.wZvYQ();
            if (strWZvYQ != null && strWZvYQ.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(strWZvYQ);
                while (matcher.find()) {
                    Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(args);
                    String strGroup = matcher.group(1);
                    Intrinsics.checkNotNull(strGroup);
                    if (!sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, strGroup)) {
                        throw new IllegalArgumentException(("Could not find " + strGroup + " in " + args + " to fill data pattern " + strWZvYQ).toString());
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) destination.mTWLV().get(strGroup);
                    ROakya rOakyaEszJ2B0a = jg4Z0Io9 != null ? jg4Z0Io9.eszJ2B0a() : null;
                    if (rOakyaEszJ2B0a == null || (strEncode = rOakyaEszJ2B0a.rjljd6i(rOakyaEszJ2B0a.eszJ2B0a(args, strGroup))) == null) {
                        strEncode = Uri.encode(String.valueOf(args.get(strGroup)));
                    }
                    stringBuffer.append(strEncode);
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        if (this.hostActivity == null) {
            intent2.addFlags(268435456);
        }
        if (navOptions != null && navOptions.zPJpxWz()) {
            intent2.addFlags(536870912);
        }
        Activity activity = this.hostActivity;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", destination.eImdmIyv());
        Resources resources = this.context.getResources();
        if (navOptions != null) {
            int iELbhX59K = navOptions.eLbhX59K();
            int iZDWsfFRp = navOptions.zDWsfFRp();
            if ((iELbhX59K <= 0 || !Intrinsics.areEqual(resources.getResourceTypeName(iELbhX59K), "animator")) && (iZDWsfFRp <= 0 || !Intrinsics.areEqual(resources.getResourceTypeName(iZDWsfFRp), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", iELbhX59K);
                Intrinsics.checkNotNull(intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", iZDWsfFRp));
            } else {
                resources.getResourceName(iELbhX59K);
                resources.getResourceName(iZDWsfFRp);
                destination.toString();
            }
        }
        this.context.startActivity(intent2);
        if (navOptions != null && this.hostActivity != null) {
            int iEszJ2B0a = navOptions.eszJ2B0a();
            int iAXYSYCVY = navOptions.aXYSYCVY();
            if ((iEszJ2B0a > 0 && Intrinsics.areEqual(resources.getResourceTypeName(iEszJ2B0a), "animator")) || (iAXYSYCVY > 0 && Intrinsics.areEqual(resources.getResourceTypeName(iAXYSYCVY), "animator"))) {
                resources.getResourceName(iEszJ2B0a);
                resources.getResourceName(iAXYSYCVY);
                destination.toString();
            } else if (iEszJ2B0a >= 0 || iAXYSYCVY >= 0) {
                this.hostActivity.overridePendingTransition(RangesKt.coerceAtLeast(iEszJ2B0a, 0), RangesKt.coerceAtLeast(iAXYSYCVY, 0));
            }
        }
        return null;
    }

    @Override // u7rjw8k1.HUwff
    public boolean yxejkub() {
        Activity activity = this.hostActivity;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}

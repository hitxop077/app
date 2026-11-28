package p563se;

import android.content.res.Resources;
import android.text.Html;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.UvR31Td;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class U080F extends Resources {
    public final String aXYSYCVY;
    public GU39Hcg eLbhX59K;
    public final N1vNRFSd eszJ2B0a;

    public U080F(Resources resources, N1vNRFSd n1vNRFSd) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.aXYSYCVY = "RestringResources";
        this.eszJ2B0a = n1vNRFSd;
        if (this.eLbhX59K == null) {
            this.eLbhX59K = GU39Hcg.eszJ2B0a;
        }
    }

    public final String[] aXYSYCVY(int i10) {
        String resourceEntryName;
        String strIvfTYNl;
        String strEszJ2B0a = VI3TfJlk.eszJ2B0a();
        try {
            resourceEntryName = getResourceEntryName(i10);
            try {
                strIvfTYNl = this.eszJ2B0a.ivfTYNl(VI3TfJlk.eszJ2B0a(), resourceEntryName, i10);
            } catch (Resources.NotFoundException unused) {
                strIvfTYNl = null;
            }
        } catch (Resources.NotFoundException unused2) {
            resourceEntryName = "";
        }
        if (strIvfTYNl != null) {
            try {
                JSONArray jSONArray = new JSONArray(strIvfTYNl);
                String[] strArr = new String[jSONArray.length()];
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    strArr[i11] = (String) jSONArray.get(i11);
                }
                return strArr;
            } catch (JSONException unused3) {
                return null;
            }
        }
        SFMiYa.eszJ2B0a.eLbhX59K(resourceEntryName, strEszJ2B0a, new Exception("Local string array for id=" + resourceEntryName + " & lang=" + strEszJ2B0a + " not found"));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    public final String eLbhX59K(int i10) {
        try {
            String strEszJ2B0a = VI3TfJlk.eszJ2B0a();
            try {
                i10 = Resources.getSystem().getString(i10);
                return i10;
            } catch (Exception unused) {
                String resourceEntryName = getResourceEntryName(i10);
                String strIvfTYNl = this.eszJ2B0a.ivfTYNl(strEszJ2B0a, resourceEntryName, i10);
                if (strIvfTYNl != null) {
                    return strIvfTYNl;
                }
                SFMiYa.eszJ2B0a.eLbhX59K(resourceEntryName, strEszJ2B0a, new Exception("Local string for id=" + resourceEntryName + " & lang=" + strEszJ2B0a + " not found"));
                return CJRJarvisApplication.getAppContext().getString(i10);
            }
        } catch (Resources.NotFoundException unused2) {
            return CJRJarvisApplication.getAppContext().getString(i10);
        }
    }

    public final CharSequence eszJ2B0a(String str) {
        return Html.fromHtml(str, 63);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i10, int i11) {
        try {
            String strELbhX59K = eLbhX59K(i10);
            if (strELbhX59K == null) {
                return super.getQuantityString(i10, i11);
            }
            try {
                JSONObject jSONObject = new JSONObject(strELbhX59K);
                if (i11 == 0 && jSONObject.optString("zero") != null) {
                    return jSONObject.optString("zero");
                }
                if (i11 == 1 && jSONObject.optString("one") != null) {
                    return jSONObject.optString("one");
                }
                if (i11 == 2 && jSONObject.optString("two") != null) {
                    return jSONObject.optString("two");
                }
                if (i11 <= 10 && jSONObject.optString("few") != null) {
                    return jSONObject.optString("few");
                }
                if (i11 <= 10 || jSONObject.optString("many") == null) {
                    return jSONObject.optString(StateTabSnapshotBuilder.GROUP_OTHER) != null ? jSONObject.optString(StateTabSnapshotBuilder.GROUP_OTHER) : super.getQuantityString(i10, i11);
                }
                return jSONObject.optString("many");
            } catch (JSONException e10) {
                UvR31Td.rJCQt16("RestringResources", "getQuantityString(id,quantity):  ", e10);
                return super.getQuantityString(i10, i11);
            }
        } catch (Resources.NotFoundException e11) {
            UvR31Td.rJCQt16("RestringResources", "getQuantityString(id,quantity):  ", e11);
            return super.getQuantityString(i10, i11);
        }
    }

    @Override // android.content.res.Resources
    public String getString(int i10) {
        String strELbhX59K = null;
        try {
            String strEszJ2B0a = this.eLbhX59K.eszJ2B0a(i10);
            if (strEszJ2B0a != null) {
                return strEszJ2B0a;
            }
            strELbhX59K = eLbhX59K(i10);
            if (strELbhX59K != null) {
                this.eLbhX59K.eLbhX59K(i10, strELbhX59K);
                return strELbhX59K;
            }
        } catch (Exception e10) {
            UvR31Td.rJCQt16("RestringResources", "getString(id,formatArgs):  ", e10);
            ivfTYNl(i10, strELbhX59K, e10.getClass().getSimpleName());
        }
        String string = super.getText(i10).toString();
        this.eLbhX59K.eLbhX59K(i10, string);
        return string;
    }

    @Override // android.content.res.Resources
    public String[] getStringArray(int i10) {
        try {
            String[] strArrAXYSYCVY = aXYSYCVY(i10);
            if (strArrAXYSYCVY != null) {
                return strArrAXYSYCVY;
            }
        } catch (Exception e10) {
            UvR31Td.rJCQt16("RestringResources", "getStringArray(id):  ", e10);
        }
        return super.getStringArray(i10);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i10) {
        try {
            String strELbhX59K = eLbhX59K(i10);
            if (strELbhX59K != null) {
                return eszJ2B0a(strELbhX59K);
            }
        } catch (Resources.NotFoundException e10) {
            UvR31Td.rJCQt16("RestringResources", "getText(id):  ", e10);
        }
        return super.getText(i10);
    }

    public final void ivfTYNl(int i10, String str, String str2) {
        String resourceEntryName = i10 + "";
        try {
            resourceEntryName = getResourceEntryName(i10);
        } catch (Exception unused) {
        }
        osx7Pl0E(resourceEntryName, str, str2);
    }

    public final void osx7Pl0E(String str, String str2, String str3) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        PI2oT3rO.AAnYcst aAnYcst = new PI2oT3rO.AAnYcst();
        aAnYcst.ivfTYNl(str);
        aAnYcst.dUI84(str2);
        aAnYcst.eLbhX59K(str3);
        n1vNRFSd.rE2D9ww(aAnYcst);
        PI2oT3rO.RFQ3AA8 rfq3aa8 = PI2oT3rO.RFQ3AA8.DeepLinkLog;
        n1vNRFSd.xAepMXB(rfq3aa8.stringValue);
        PI2oT3rO.qLLw0g(n1vNRFSd, rfq3aa8.stringValue, CJRJarvisApplication.getAppContext());
    }

    public N1vNRFSd zDWsfFRp() {
        return this.eszJ2B0a;
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i10, CharSequence charSequence) {
        try {
            String strELbhX59K = eLbhX59K(i10);
            if (strELbhX59K != null) {
                return eszJ2B0a(strELbhX59K);
            }
        } catch (Resources.NotFoundException e10) {
            UvR31Td.rJCQt16("RestringResources", "getText(id,def):  ", e10);
        }
        return super.getText(i10, charSequence);
    }

    @Override // android.content.res.Resources
    public String getString(int i10, Object... objArr) {
        try {
            String strEszJ2B0a = this.eLbhX59K.eszJ2B0a(i10);
            if (strEszJ2B0a != null) {
                return String.format(strEszJ2B0a, objArr);
            }
            String strELbhX59K = eLbhX59K(i10);
            if (strELbhX59K != null) {
                this.eLbhX59K.eLbhX59K(i10, strELbhX59K);
                return String.format(strELbhX59K, objArr);
            }
            String str = String.format(super.getText(i10).toString(), objArr);
            this.eLbhX59K.eLbhX59K(i10, str);
            return str;
        } catch (Exception e10) {
            UvR31Td.rJCQt16("RestringResources", "getString(id,formatArgs):  ", e10);
            ivfTYNl(i10, null, e10.getClass().getSimpleName());
        }
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i10, int i11, Object... objArr) {
        try {
            String strELbhX59K = eLbhX59K(i10);
            if (strELbhX59K == null) {
                return super.getQuantityString(i10, i11, objArr);
            }
            try {
                JSONObject jSONObject = new JSONObject(strELbhX59K);
                if (i11 == 0 && jSONObject.optString("zero") != null) {
                    return jSONObject.optString("zero");
                }
                if (i11 == 1 && jSONObject.optString("one") != null) {
                    return jSONObject.optString("one");
                }
                if (i11 == 2 && jSONObject.optString("two") != null) {
                    return jSONObject.optString("two");
                }
                if (i11 <= 10 && jSONObject.optString("few") != null) {
                    return jSONObject.optString("few");
                }
                if (i11 > 10 && jSONObject.optString("many") != null) {
                    return jSONObject.optString("many");
                }
                if (jSONObject.optString(StateTabSnapshotBuilder.GROUP_OTHER) != null) {
                    return jSONObject.optString(StateTabSnapshotBuilder.GROUP_OTHER);
                }
                return super.getQuantityString(i10, i11, objArr);
            } catch (JSONException e10) {
                UvR31Td.rJCQt16("RestringResources", "getQuantityString(id,quantity,formatArgs):  ", e10);
                return super.getQuantityString(i10, i11, objArr);
            }
        } catch (Resources.NotFoundException e11) {
            UvR31Td.rJCQt16("RestringResources", "getQuantityString(id,quantity,formatArgs):  ", e11);
            return super.getQuantityString(i10, i11, objArr);
        }
    }
}

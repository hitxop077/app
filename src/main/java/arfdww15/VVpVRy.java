package arfdww15;

import android.content.res.AssetManager;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy {
    public XmlPullParser aXYSYCVY;
    public final ssvz6b3.AAnYcst eszJ2B0a;

    public VVpVRy(ssvz6b3.AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    public final void aXYSYCVY(AssetManager assetManager, File file) {
        this.aXYSYCVY = assetManager.openXmlResourceParser(ssvz6b3.AAnYcst.eLbhX59K(assetManager, file), "AndroidManifest.xml");
    }

    public final long eszJ2B0a() throws XmlPullParserException, IOException {
        int next;
        if (this.aXYSYCVY == null) {
            throw new XmlPullParserException("Manifest file needs to be loaded before parsing.");
        }
        do {
            next = this.aXYSYCVY.next();
            if (next == 2) {
                if (!this.aXYSYCVY.getName().equals("manifest")) {
                    break;
                }
                String attributeValue = this.aXYSYCVY.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCode");
                String attributeValue2 = this.aXYSYCVY.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCodeMajor");
                if (attributeValue == null) {
                    throw new XmlPullParserException("Manifest entry doesn't contain 'versionCode' attribute.");
                }
                try {
                    int i10 = Integer.parseInt(attributeValue);
                    if (attributeValue2 == null) {
                        return i10;
                    }
                    try {
                        return (((long) Integer.parseInt(attributeValue2)) << 32) | (((long) i10) & 4294967295L);
                    } catch (NumberFormatException e10) {
                        throw new XmlPullParserException(String.format("Couldn't parse versionCodeMajor to int: %s", e10.getMessage()));
                    }
                } catch (NumberFormatException e11) {
                    throw new XmlPullParserException(String.format("Couldn't parse versionCode to int: %s", e11.getMessage()));
                }
            }
        } while (next != 1);
        throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
    }
}

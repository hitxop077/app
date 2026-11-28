package d8h6an;

import arfdww15.Ctz0A;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public static final Ctz0A eLbhX59K = new Ctz0A("LocalTestingConfigParser");
    public final JmXmcSi aXYSYCVY = Jg4Z0Io9.eLbhX59K();
    public final XmlPullParser eszJ2B0a;

    public RFQ3AA8(XmlPullParser xmlPullParser) {
        this.eszJ2B0a = xmlPullParser;
    }

    public static /* synthetic */ void aXYSYCVY(final RFQ3AA8 rfq3aa8) throws XmlPullParserException, IOException {
        for (int i10 = 0; i10 < rfq3aa8.eszJ2B0a.getAttributeCount(); i10++) {
            if ("defaultErrorCode".equals(rfq3aa8.eszJ2B0a.getAttributeName(i10))) {
                rfq3aa8.aXYSYCVY.eszJ2B0a(lh70f7s.MY3jR.eszJ2B0a(rfq3aa8.eszJ2B0a.getAttributeValue(i10)));
            }
        }
        rfq3aa8.ivfTYNl("split-install-error", new RkdvoZ() { // from class: d8h6an.XR9Xco
            @Override // d8h6an.RkdvoZ
            public final void zza() throws XmlPullParserException {
                RFQ3AA8.eLbhX59K(this.eszJ2B0a);
            }
        });
    }

    public static /* synthetic */ void eLbhX59K(RFQ3AA8 rfq3aa8) throws XmlPullParserException {
        String attributeValue = null;
        String attributeValue2 = null;
        for (int i10 = 0; i10 < rfq3aa8.eszJ2B0a.getAttributeCount(); i10++) {
            if ("module".equals(rfq3aa8.eszJ2B0a.getAttributeName(i10))) {
                attributeValue = rfq3aa8.eszJ2B0a.getAttributeValue(i10);
            }
            if ("errorCode".equals(rfq3aa8.eszJ2B0a.getAttributeName(i10))) {
                attributeValue2 = rfq3aa8.eszJ2B0a.getAttributeValue(i10);
            }
        }
        if (attributeValue == null || attributeValue2 == null) {
            throw new XmlPullParserException(String.format("'%s' element does not contain 'module'/'errorCode' attributes.", "split-install-error"), rfq3aa8.eszJ2B0a, null);
        }
        rfq3aa8.aXYSYCVY.zDWsfFRp().put(attributeValue, Integer.valueOf(lh70f7s.MY3jR.eszJ2B0a(attributeValue2)));
        while (rfq3aa8.eszJ2B0a.next() != 3) {
        }
    }

    public static Jg4Z0Io9 eszJ2B0a(File file) {
        File file2 = new File(file, "local_testing_config.xml");
        if (!file2.exists()) {
            return Jg4Z0Io9.eszJ2B0a;
        }
        try {
            FileReader fileReader = new FileReader(file2);
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(fileReader);
                final RFQ3AA8 rfq3aa8 = new RFQ3AA8(xmlPullParserNewPullParser);
                rfq3aa8.ivfTYNl("local-testing-config", new RkdvoZ() { // from class: d8h6an.LksRT6
                    @Override // d8h6an.RkdvoZ
                    public final void zza() throws XmlPullParserException, IOException {
                        this.eszJ2B0a.zDWsfFRp();
                    }
                });
                Jg4Z0Io9 jg4Z0Io9IvfTYNl = rfq3aa8.aXYSYCVY.ivfTYNl();
                fileReader.close();
                return jg4Z0Io9IvfTYNl;
            } catch (Throwable th2) {
                try {
                    fileReader.close();
                } catch (Throwable th3) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                    } catch (Exception unused) {
                    }
                }
                throw th2;
            }
        } catch (IOException | RuntimeException | XmlPullParserException e10) {
            eLbhX59K.ivfTYNl("%s can not be parsed, using default. Error: %s", "local_testing_config.xml", e10.getMessage());
            return Jg4Z0Io9.eszJ2B0a;
        }
    }

    public final void ivfTYNl(String str, RkdvoZ rkdvoZ) throws XmlPullParserException, IOException {
        while (true) {
            int next = this.eszJ2B0a.next();
            if (next == 3 || next == 1) {
                return;
            }
            if (this.eszJ2B0a.getEventType() == 2) {
                if (!this.eszJ2B0a.getName().equals(str)) {
                    throw new XmlPullParserException(String.format("Expected '%s' tag but found '%s'.", str, this.eszJ2B0a.getName()), this.eszJ2B0a, null);
                }
                rkdvoZ.zza();
            }
        }
    }

    public final /* synthetic */ void zDWsfFRp() throws XmlPullParserException, IOException {
        ivfTYNl("split-install-errors", new RkdvoZ() { // from class: d8h6an.H8UuVVi
            @Override // d8h6an.RkdvoZ
            public final void zza() throws XmlPullParserException, IOException {
                RFQ3AA8.aXYSYCVY(this.eszJ2B0a);
            }
        });
    }
}

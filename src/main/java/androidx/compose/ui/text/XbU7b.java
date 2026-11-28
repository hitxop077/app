package androidx.compose.ui.text;

import android.text.Editable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b implements ContentHandler {
    public final Editable aXYSYCVY;
    public final ContentHandler eszJ2B0a;

    public XbU7b(ContentHandler contentHandler, Editable editable) {
        this.eszJ2B0a = contentHandler;
        this.aXYSYCVY = editable;
    }

    public final void aXYSYCVY(Attributes attributes) {
        int length = attributes.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            String localName = attributes.getLocalName(i10);
            if (localName == null) {
                localName = "";
            }
            String value = attributes.getValue(i10);
            String str = value != null ? value : "";
            if (localName.length() > 0 && str.length() > 0) {
                int length2 = this.aXYSYCVY.length();
                this.aXYSYCVY.setSpan(new W7Cnq5(localName, str), length2, length2, 17);
            }
        }
    }

    @Override // org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i10, int i11) throws SAXException {
        this.eszJ2B0a.characters(cArr, i10, i11);
    }

    @Override // org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        this.eszJ2B0a.endDocument();
    }

    @Override // org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) throws SAXException {
        if (Intrinsics.areEqual(str2, "annotation")) {
            eszJ2B0a();
        } else {
            this.eszJ2B0a.endElement(str, str2, str3);
        }
    }

    @Override // org.xml.sax.ContentHandler
    public void endPrefixMapping(String str) throws SAXException {
        this.eszJ2B0a.endPrefixMapping(str);
    }

    public final void eszJ2B0a() {
        Editable editable = this.aXYSYCVY;
        Object[] spans = editable.getSpans(0, editable.length(), W7Cnq5.class);
        ArrayList arrayList = new ArrayList();
        for (Object obj : spans) {
            if (this.aXYSYCVY.getSpanFlags((W7Cnq5) obj) == 17) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) arrayList.get(i10);
            int spanStart = this.aXYSYCVY.getSpanStart(w7Cnq5);
            int length = this.aXYSYCVY.length();
            this.aXYSYCVY.removeSpan(w7Cnq5);
            if (spanStart != length) {
                this.aXYSYCVY.setSpan(w7Cnq5, spanStart, length, 33);
            }
        }
    }

    @Override // org.xml.sax.ContentHandler
    public void ignorableWhitespace(char[] cArr, int i10, int i11) throws SAXException {
        this.eszJ2B0a.ignorableWhitespace(cArr, i10, i11);
    }

    @Override // org.xml.sax.ContentHandler
    public void processingInstruction(String str, String str2) throws SAXException {
        this.eszJ2B0a.processingInstruction(str, str2);
    }

    @Override // org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator) {
        this.eszJ2B0a.setDocumentLocator(locator);
    }

    @Override // org.xml.sax.ContentHandler
    public void skippedEntity(String str) throws SAXException {
        this.eszJ2B0a.skippedEntity(str);
    }

    @Override // org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        this.eszJ2B0a.startDocument();
    }

    @Override // org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        if (!Intrinsics.areEqual(str2, "annotation")) {
            this.eszJ2B0a.startElement(str, str2, str3, attributes);
        } else if (attributes != null) {
            aXYSYCVY(attributes);
        }
    }

    @Override // org.xml.sax.ContentHandler
    public void startPrefixMapping(String str, String str2) throws SAXException {
        this.eszJ2B0a.startPrefixMapping(str, str2);
    }
}

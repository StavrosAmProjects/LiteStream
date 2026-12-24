package android.util

import org.kxml2.io.KXmlParser
import org.xmlpull.v1.XmlPullParser

object Xml {
    /** Android's pull parser is kXML; the same library is used here. */
    @JvmStatic fun newPullParser(): XmlPullParser = KXmlParser()
}

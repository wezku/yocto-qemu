SUMMARY = "React Demo built from local source"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://react-demo \
           file://react-demo.conf"

S = "${WORKDIR}/react-demo"

DEPENDS += "nodejs-native"

do_compile() {
    cd ${S}
    npm install
    npm run build
}

do_install() {
    install -d ${D}${datadir}/react-demo
    cp -r ${S}/dist/* ${D}${datadir}/react-demo/
    install -d ${D}${sysconfdir}/nginx/conf.d
    install -m 0644 ${WORKDIR}/react-demo.conf ${D}${sysconfdir}/nginx/conf.d/react-demo.conf
}

FILES:${PN} += "${datadir}/react-demo \
                ${sysconfdir}/nginx/conf.d/react-demo.conf"
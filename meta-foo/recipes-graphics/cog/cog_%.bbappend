FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI += "file://cog.service"

inherit systemd

SYSTEMD_PACKAGES = "${PN}"
SYSTEMD_SERVICE:${PN} = "cog.service"
SYSTEMD_AUTO_ENABLE = "enable"

do_install:append() {
    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/cog.service ${D}${systemd_system_unitdir}
}
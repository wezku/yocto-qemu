do_install:append() {
    rm -f ${D}${sysconfdir}/nginx/sites-enabled/*
    rm -f ${D}${sysconfdir}/nginx/conf.d/default.conf
}
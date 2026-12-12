#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
###########################################################
#
# Install Script for Short Message Gateway Applications.
# Run as root to install. 
###########################################################
#

####################################################
# Change these variables to fix your system
####################################################

# Change Prefix to install to other directory

PREFIX=/usr/local

BINDIR=${PREFIX}/sbin
LIBDIR=${PREFIX}/lib
CONFDIR=/etc/smg/conf


# Change USER/GROUP to other user/group you want
USER=smg
GROUP=sms

####################################################
#
# !!! DO NOT CHANGE THE FOLLOWING !!!
####################################################

LN="ln -s"

INSTALL_BIN="./install-sh -c -m 755"
INSTALL_DATA="./install-sh -c -m 644"
INSTALL_DIR="./install-sh -d"

PROGS="vspomon vsptmon vsposch cleaner"

CONFFILES="attributes.xml \
	attributevalues.xml \
	cmims.xml \
	proc.conf \
	routesets.xml \
	cmims_downlink.xml \
	cmims_uplink.xml \
	server.xml \
	tobefiltered" 

XERCESC_LIB=libxerces-c1_7_0.so
LIBS=${XERCESC_LIB}

#
# 1. Install program binaries
###########################

echo "Installing programs ..."
if [ ! -d ${BINDIR} ]; then
  ${INSTALL_DIR} ${BINDIR}
fi
for prog in ${PROGS}; do
  echo "Install $prog"
  ${INSTALL_BIN} -o ${USER} -g ${GROUP} $prog ${BINDIR}
done

#
# 2. Install Share XML Parser Library
#######################################

echo "Install libraries ..."
if [ ! -d ${LIBDIR} ]; then
  ${INSTALL_DIR} ${LIBDIR}
fi
echo "Install ${XERCESC_LIB} ..."
${INSTALL_DATA} ${XERCESC_LIB} ${LIBDIR}
${LN} ${LIBDIR}/${XERCESC_LIB} ${LIBDIR}/libxerces-c.so 

#
# 3. Install configuration files
####################################

echo "Install configuration files ..."
if [ ! -d ${CONFDIR} ]; then
  ${INSTALL_DIR} -o ${USER} -g ${GROUP} ${CONFDIR}
fi
for file in ${CONFFILES}; do
  ${INSTALL_DATA} -o ${USER} -g ${GROUP} conf/$file ${CONFDIR}
done

# end

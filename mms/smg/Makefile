#=====================================================
#
# Makefile for Short Message Gateway
#
#=====================================================

include Makefile.incl

PREFIX = 
CC = gcc
CXX = g++
CFLAGS = -g -O2
CXXFLAGS = -g -O2
LDFLAGS = 

COMMON_DIR = common
DB_DIR = db
UTIL_DIR = util
VSPOMON_DIR = vspomon
VSPTMON_DIR = vsptmon
CONF_DIR = conf
SCHEDULER_DIR = scheduler
LIB_DIR = lib
RELEASE_DIR = smgfe-1.0-bin

INSTALL_BIN = ./install-sh -c -m 755
INSTALL_DIR = ./install-sh -d

all:: prepair util db common vspomon vsptmon scheduler

prepair::
	@echo "Prepairing build directory ..."
	${MKDIR} -p ${SMGLIB_DIR}
	${MKDIR} -p ${HEADER_DIR}

common::
	@echo "Building in common ..."
	${MAKE} -C ${COMMON_DIR}

util::
	@echo "Building in util ..."
	${MAKE} -C ${UTIL_DIR}

db::
	@echo "Building in db ..."
	${MAKE} -C ${DB_DIR}

vspomon::
	@echo "Building in vspomon ... "
	${MAKE} -C ${VSPOMON_DIR}
	cp ${VSPOMON_DIR}/vspomon ${HOME}/bin

vsptmon::
	@echo "Building in vsptmon ..."
	${MAKE} -C ${VSPTMON_DIR}
	cp ${VSPTMON_DIR}/vsptmon ${HOME}/bin

scheduler::
	@echo "Building in scheduler ..."
	${MAKE} -C ${SCHEDULER_DIR}

install::
	@echo "Installing ..."
	${MAKE} -C ${VSPOMON_DIR} install
	${MAKE} -C ${VSPTMON_DIR} install
	${MAKE} -C ${SCHEDULER_DIR} install
	${MAKE} -C ${CONF_DIR} install

release::
	@echo "Making release package ..."
	if [ ! -d ${RELEASE_DIR} ]; then \
	  ${INSTALL_DIR} ${RELEASE_DIR}; \
	fi
	${INSTALL_BIN} install.sh ${RELEASE_DIR}
	${INSTALL_BIN} install-sh ${RELEASE_DIR}
	${MAKE} -C ${VSPOMON_DIR} $@
	${MAKE} -C ${VSPTMON_DIR} $@
	${MAKE} -C ${SCHEDULER_DIR} $@
	${MAKE} -C ${CONF_DIR} $@
	${MAKE} -C ${LIB_DIR} $@
	${TAR} ${RELEASE_DIR}.tar ${RELEASE_DIR}
	${GZIP} ${RELEASE_DIR}.tar

clean::
	@echo "Cleaning ... "
	${MAKE} -C ${COMMON_DIR} clean
	${MAKE} -C ${UTIL_DIR} clean
	${MAKE} -C ${DB_DIR} clean
	${MAKE} -C ${VSPOMON_DIR} clean
	${MAKE} -C ${VSPTMON_DIR} clean
	${MAKE} -C ${SCHEDULER_DIR} clean
	${MAKE} -C ${LIB_DIR} clean
	if [ -d ${RELEASE_DIR} ]; then \
	  ${RM} -rf ${RELEASE_DIR}; \
	fi


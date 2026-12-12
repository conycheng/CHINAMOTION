# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.

# MySQL-Front Dump 2.0
#
# Host: 211.78.82.43   Database: CHT
#--------------------------------------------------------
# Server version 3.23.40-log




#
# Table structure for table 'BEANFIGHT'
#
DROP TABLE 'BENFIGHT';
CREATE TABLE `BEANFIGHT` (
  `FIGHT_SERIAL` int(11) default NULL,
  `FIGHT_ROOM` int(11) default NULL,
  `FIGHT_ORDER` int(11) default NULL,
  `MEMBER_MOBILE` varchar(20) default NULL,
  `FIGHT_SIDE` varchar(20) default NULL,
  `FIGHT_MDATE` varchar(19) default NULL,
  `FIGHT_DATE` varchar(19) default NULL,
  `FIGHT_STATUS` char(1) default NULL,
  `FIGHT_ANS1` varchar(10) default NULL,
  `FIGHT_ANS2` varchar(10) default NULL,
  `FIGHT_KIND` varchar(10) default NULL,
  `FIGHT_CARD` varchar(60) default NULL
) TYPE=MyISAM;



#
# Table structure for table 'BEANLOGIN'
#
DROP TABLE 'BEANLOGIN';
CREATE TABLE `BEANLOGIN` (
  `LOGIN_SERIAL` int(11) default NULL,
  `MEMBER_MOBILE` varchar(20) default NULL,
  `LOGIN_DATE` varchar(19) default NULL,
  `BEAN_PHASE` char(1) default NULL,
  `LOGIN_COM` varchar(70) default NULL,
  `BEAN_SCORE` int(11) default NULL
) TYPE=MyISAM;



#
# Table structure for table 'BEANMB'
#

CREATE TABLE `BEANMB` (
  `BEAN_SERIAL` int(11) default NULL,
  `MEMBER_MOBILE` varchar(20) default NULL,
  `BEAN_BELONG` varchar(10) default NULL,
  `BEAN_WEIGHT` int(11) default NULL,
  `BEAN_HIGHT` int(11) default NULL,
  `BEAN_FRUITAGE` int(11) default NULL,
  `BEAN_PHASE` char(1) default NULL,
  `BEAN_DIE` char(1) default NULL,
  `BEAN_FIGHT` varchar(10) default NULL,
  `MEMBER_NICK` varchar(40) default NULL,
  `BEAN_SCORE` int(11) default NULL
) TYPE=MyISAM;



#
# Table structure for table 'BEANSET'
#

CREATE TABLE `BEANSET` (
  `SET_SERIAL` int(11) default NULL,
  `SET_ID` varchar(20) default NULL,
  `SET_USE` varchar(20) default NULL,
  `SET_WEIGHT` int(11) default NULL,
  `SET_HIGHT` int(11) default NULL,
  `SET_FRUITAGE` int(11) default NULL,
  `SET_NAME` varchar(20) default NULL,
  `SET_VALUE` int(11) default NULL
) TYPE=MyISAM;



#
# Table structure for table 'BEANTESTBUF'
#

CREATE TABLE `BEANTESTBUF` (
  `BUFFER_SERIAL` int(11) default NULL,
  `BUFFER_DATE` varchar(19) default NULL,
  `BUFFER_DIE` char(1) default NULL,
  `TEST_SERIAL` int(11) default NULL,
  `TEST_ANSWER` char(1) default NULL,
  `MEMBER_MOBILE` varchar(20) default NULL
) TYPE=MyISAM;



#
# Table structure for table 'GAMECODE'
#

CREATE TABLE `GAMECODE` (
  `GAME_SERIAL` int(11) default NULL,
  `GAME_METHOD` varchar(15) default NULL,
  `GAME_CODE` char(2) default NULL,
  `GAME_NAME` varchar(20) default NULL
) TYPE=MyISAM;



#
# Table structure for table 'RANKA'
#

CREATE TABLE `RANKA` (
  `MEMBER_MOBILE` varchar(20) NOT NULL default '',
  `RANKA_DATE` varchar(19) NOT NULL default '',
  `RANKA_SCORE` int(11) NOT NULL default '0',
  `RANKA_CDATE` int(11) NOT NULL default '0'
) TYPE=MyISAM;



#
# Table structure for table 'RANKB'
#

CREATE TABLE `RANKB` (
  `MEMBER_MOBILE` varchar(20) NOT NULL default '',
  `RANKB_DATE` varchar(19) NOT NULL default '',
  `RANKB_SCORE` int(11) NOT NULL default '0',
  `RANKB_CDATE` int(11) NOT NULL default '0'
) TYPE=MyISAM;



#
# Table structure for table 'RANKD'
#

CREATE TABLE `RANKD` (
  `MEMBER_MOBILE` varchar(20) NOT NULL default '',
  `RANKD_DATE` varchar(19) NOT NULL default '',
  `RANKD_SCORE` int(11) NOT NULL default '0',
  `RANKD_CDATE` int(11) NOT NULL default '0'
) TYPE=MyISAM;



#
# Table structure for table 'SMSINLOG'
#

CREATE TABLE `SMSINLOG` (
  `SMSIN_SERIAL` int(11) default NULL,
  `SMSIN_DATE` varchar(19) default NULL,
  `SMSIN_SENDER` varchar(20) default NULL,
  `SMSIN_RECEIVER` varchar(20) default NULL,
  `SMSIN_CONTENT` varchar(160) default NULL,
  `SMSIN_STATUS` char(1) default NULL,
  `SMSIN_ISPIC` char(1) default NULL,
  `GAME_CODE` varchar(10) default NULL
) TYPE=MyISAM;



#
# Table structure for table 'SMSOUTLOG'
#

CREATE TABLE `SMSOUTLOG` (
  `SMSOUT_SERIAL` int(11) default NULL,
  `SMSOUT_DATE` varchar(19) default NULL,
  `SMSOUT_SENDER` varchar(20) default NULL,
  `SMSOUT_RECEIVER` varchar(20) default NULL,
  `SMSOUT_CONTENT` varchar(160) default NULL,
  `SMSOUT_STATUS` char(1) default NULL,
  `SMSOUT_ISPIC` varchar(20) default NULL,
  `GAME_CODE` varchar(10) default NULL
) TYPE=MyISAM;


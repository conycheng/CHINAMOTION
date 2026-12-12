# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.

# MySQL-Front Dump 2.0
#
# Host: 211.78.82.43   Database: CHT
#--------------------------------------------------------
# Server version 3.23.40-log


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
# Table structure for table 'PENGUIN_STATUS'
#

CREATE TABLE `PENGUIN_STATUS` (
  `PHONE` varchar(20) default NULL,
  `WEIGHT` varchar(10) default NULL,
  `HEIGHT` varchar(10) default NULL,
  `EVENT` varchar(100) default NULL,
  `STAGE` varchar(10) default NULL,
  `DAY` int(11) default NULL,
  `EVENT_TIME` varchar(10) default NULL,
  `START_TIME` varchar(50) default NULL,
  `ALIVE` varchar(10) default NULL,
  `DAYBIRTH` varchar(50) default NULL,
  `TIME_OUT` varchar(50) default NULL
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


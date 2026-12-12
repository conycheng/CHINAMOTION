# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.

# MySQL-Front Dump 2.0
#
# Host: 211.78.82.43   Database: CHT
#--------------------------------------------------------
# Server version 3.23.40-log
 
 
#
# Table structure for table 'PENGUIN_COMMAND'
#
 
CREATE TABLE `PENGUIN_COMMAND` (
  `COMMAND` varchar(30) default NULL,
  `EXPLAINATION` varchar(140) default NULL,
  `COMMAND_CODE` varchar(20) default NULL,
  `STAGE` varchar(10) default NULL,
  `ANSWER` varchar(140) default NULL,
  `PIC1` varchar(30) default NULL,
  `PIC2` varchar(30) default NULL
) TYPE=MyISAM;
 
 
 
#
# Dumping data for table 'PENGUIN_COMMAND'
#
INSERT INTO `PENGUIN_COMMAND` VALUES("孵蛋H","您的企鹅蛋温度不足，请在1小时内回复H立刻回去孵蛋","H","1","~~孵蛋中~~，如需游戏指令，请回复C","1g.bmp","1h1.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("取暖W","您的企鹅觉得很冷耶，请在1小时内回复W帮他取暖吧","W","2","生火取暖中...，如需游戏指令，请回复C","2h.bmp","2w.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("游玩P","您的企鹅发呆了，请在1小时内回复P让他去玩吧","P","2","打球啰! 真好玩!，如需游戏指令，请回复C","2i.bmp","2p.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("游泳S","您的企鹅发呆了，请在1小时内回复S让他去玩吧","S","2","浮潜啰! 真好玩!，如需游戏指令，请回复C","2i.bmp","2s.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("看医生D","您的企鹅生病了，请在1小时内回复D需要去看医生","D","2","你的企鹅正在接受治疗...，如需游戏指令，请回复C","2j.bmp","2d.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("检视C","请回复F喂食, W取暖, P游玩, S游泳, D看医生, V查看你的企鹅的状况, A游戏说明","C","2","请回复F喂食, W取暖, P游玩, S游泳, D看医生, V查看你的企鹅的状况, PNA游戏说明","","");
INSERT INTO `PENGUIN_COMMAND` VALUES("取暖W","您的企鹅觉得很冷耶，请在1小时内回复W帮他取暖吧","W","3","生火取暖中...，如需游戏指令，请回复C","3h.bmp","3w.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("游玩P","您的企鹅发呆了，请在1小时内回复P让他去玩吧","P","3","带上我的救生圈...玩水啰，如需游戏指令，请回复C","3i.bmp","3p.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("游泳S","您的企鹅发呆了，请在1小时内回复S让他去玩吧","S","3","潜水啰!　海底的世界更好玩，如需游戏指令，请回复C","3i.bmp","3s.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("求偶O","您的企鹅想谈恋爱了，请在1小时内回复O帮他介绍女友吧","O","3","嗯...恋爱的感觉真好，如需游戏指令，请回复C","3j.bmp","3o.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("看医生D","您的企鹅生病了，需要在1小时内回复D去看医生","D","3","你的企鹅正在接受治疗...，如需游戏指令，请回复C","3k.bmp","3d.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("逃离海豹\的猎食,往左L,往右R","危险！危险！有海豹\在追你的企鹅，快逃吧，请在1小时内回复，往左逃L或往右逃R\n","L","3","呼! 真危险...逃过海豹\的猎食，如需游戏指令，请回复C","3l.bmp","3llive.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("","动物园中所有的企鹅宝宝都在睡觉了喔，请勿打扰！","SLEEP","","动物园中所有的企鹅宝宝都在睡觉了喔，请勿打扰！","3r.bmp","3r.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("","Oh! YA! 你已经成就了一个美满的家庭，欢迎您再度认养新的企鹅。","FAM","3","Oh! YA! 你已经成就了一个美满的家庭，欢迎您再度认养新的企鹅。","destiny.bmp","destiny.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("","企鹅蛋已经孵化成可爱的小企鹅了，查看游戏指令请回复C","BIR","","","2c1.bmp","2c1.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("逃离海豹\的猎食,往左L,往右R","危险！危险！有海豹\在追你的企鹅，快逃吧，请在1小时内回复，往左逃L或往右逃R\n","R","3","呼! 真危险...逃过海豹\的猎食，如需游戏指令，请回复C","3l.bmp","3llive.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("认领O","您已认领企鹅蛋，若努力的回复H孵蛋的话，小企鹅明天就会孵化喔! C可检视所有目前可用的指令","O","1","您已认领企鹅蛋，若努力回复H孵蛋的话，小企鹅明天就会孵化喔! C可检视所有目前可用的指令,V查看你的企鹅的状况,A游戏说明","1g.bmp","1g.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("","YA!! 我长大了，庆祝一下吧！查看游戏指令请回复C","GROW","","","grow.bmp","grow.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("检视C","请回复H孵蛋, V查看你的企鹅蛋的状况, A游戏说明","C","1","请回复H孵蛋, V查看你的企鹅蛋的状况, A游戏说明","","");
INSERT INTO `PENGUIN_COMMAND` VALUES("N","你目前并没有领养企鹅，请回到游戏目录回复PLAY重新领养，谢谢〈本服务仅适用于Nokia各型手机〉","W","1","你目前并没有领养企鹅，请回到游戏目录回复PLAY重新领养，谢谢〈本服务仅适用于Nokia各型手机〉","","");
INSERT INTO `PENGUIN_COMMAND` VALUES("","第一天帮助企鹅蛋孵化。二到十五天扶养小企鹅成长。十六到三十天经历成鸟企鹅生活。可用指令与企鹅互动或每三小时通知你。企鹅从晚上九点睡到早上九点","A","1","第一天企鹅蛋孵化。二到十五天小企鹅成长。十六到三十天成鸟企鹅生活。可用指令与企鹅互动或每三小时通知你。企鹅从晚上九点睡到早上九点","","");
INSERT INTO `PENGUIN_COMMAND` VALUES("","第一天帮助企鹅蛋孵化。二到十五天扶养小企鹅成长。十六到三十天经历成鸟企鹅生活。可用指令与企鹅互动或每三小时通知你。企鹅从晚上九点睡到早上九点","A","2","第一天企鹅蛋孵化。二到十五天小企鹅成长。十六到三十天成鸟企鹅生活。可用指令与企鹅互动或每三小时通知你。企鹅从晚上九点睡到早上九点","","");
INSERT INTO `PENGUIN_COMMAND` VALUES("","第一天帮助企鹅蛋孵化。二到十五天扶养小企鹅成长。十六到三十天经历成鸟企鹅生活。可用指令与企鹅互动或每三小时通知你。企鹅从晚上九点睡到早上九点","A","3","第一天企鹅蛋孵化。二到十五天小企鹅成长。十六到三十天成鸟企鹅生活。可用指令与企鹅互动或每三小时通知你。企鹅从晚上九点睡到早上九点","","");
INSERT INTO `PENGUIN_COMMAND` VALUES("喂食F","您的企鹅肚子饿了，请在1小时内回复F赶快喂他","F","2","小企鹅吃饭中...，如需游戏指令，请回复C","2g.bmp","2f.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("觅食H","您的企鹅肚子饿了，请在1小时内请回复H赶快让他去抓鱼吃","H","3","你的企鹅正在抓鱼中...，如需游戏指令，请回复C","3g.bmp","3u1.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("检视C","请回复H觅食, W取暖, P游玩, S游泳, O求偶, D看医生,V查看你的企鹅的状况, A游戏说明","C","3","请回复H觅食, W取暖, P游玩, S游泳, O求偶, D看医生,V查看你的企鹅的状况, A游戏说明","","");
INSERT INTO `PENGUIN_COMMAND` VALUES("","因为你没有认真照顾，您的企鹅已经死亡，为您致上最高的歉意，请回复PLAY重新领养企鹅蛋","DIE","4","因为你没有认真照顾，您的企鹅已经死亡，为您致上最高的歉意，请回复PLAY重新领养企鹅蛋","2die.bmp","2die.bmp");
INSERT INTO `PENGUIN_COMMAND` VALUES("","喂食F，取暖W，游玩P，游泳S，看医生D，检视C，A游戏说明","M","2","喂食F，取暖W，游玩P，游泳S，看医生D，检视C","","");
INSERT INTO `PENGUIN_COMMAND` VALUES("游戏指令M","孵蛋H，检视C，A游戏说明","M","1","孵蛋H，检视C","","");
INSERT INTO `PENGUIN_COMMAND` VALUES("","觅食H取暖W游玩P游泳S求偶O看医生D检视C，A游戏说明","M","3","觅食H取暖W游玩P游泳S求偶O看医生D检视C","","");


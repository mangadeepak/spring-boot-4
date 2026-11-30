CREATE TABLE `users` (
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL,
  `enabled` tinyint NOT NULL,
  PRIMARY KEY (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1;


INSERT INTO `users` VALUES
	('neil','{noop}password',1),
	('deepak','{noop}password',1),
	('tanu','{noop}password',1);


CREATE TABLE `authorities` (
  `username` varchar(50) NOT NULL,
  `authority` varchar(50) NOT NULL,
  UNIQUE KEY `authorities_idx_1` (`username`, `authority`),
  CONSTRAINT `authorities_ibfkx_1`
  FOREIGN KEY (`username`)
  REFERENCES `users` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1;

INSERT INTO `authorities` VALUES
	('neil', 'ROLE_MANAGER'),
	('neil', 'ROLE_EMPLOYEE'),
	('neil', 'ROLE_ADMIN'),
	('tanu', 'ROLE_MANAGER'),
	('tanu', 'ROLE_EMPLOYEE'),
	('deepak', 'ROLE_EMPLOYEE');


  ----- To Create custom tables for spring security
  CREATE TABLE `members` (
  `user_id` varchar(50) NOT NULL,
  `pw` varchar(68) NOT NULL,
  `active` tinyint NOT NULL,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1;


INSERT INTO `members` VALUES
	('neil','{bcrypt}$2a$12$c/W92fscO4QCFG/7/V.jZOoGYK4ALd7W4/0GG7Vf2E9D90G1D8RMi',1),
	('deepak','{bcrypt}$2a$12$c/W92fscO4QCFG/7/V.jZOoGYK4ALd7W4/0GG7Vf2E9D90G1D8RMi',1),
	('tanu','{bcrypt}$2a$12$c/W92fscO4QCFG/7/V.jZOoGYK4ALd7W4/0GG7Vf2E9D90G1D8RMi',1);


CREATE TABLE `roles` (
  `user_id` varchar(50) NOT NULL,
  `role` varchar(50) NOT NULL,
  UNIQUE KEY `roles_idx_1` (`user_id`, `role`),
  CONSTRAINT `roles_ibfkx_1`
  FOREIGN KEY (`user_id`)
  REFERENCES `members` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1;

INSERT INTO `roles` VALUES
	('neil', 'ROLE_MANAGER'),
	('neil', 'ROLE_EMPLOYEE'),
	('neil', 'ROLE_ADMIN'),
	('tanu', 'ROLE_MANAGER'),
	('tanu', 'ROLE_EMPLOYEE'),
	('deepak', 'ROLE_EMPLOYEE');
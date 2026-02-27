CREATE TABLE `roles` (
  `user_id` int NOT NULL,
  `role` varchar(50) NOT NULL,
  UNIQUE KEY `authorities5_idx_1` (`user_id`,`role`),
  CONSTRAINT `authorities5_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;


INSERT INTO `users`
(full_name,email,password,phone_number,address,token)
VALUES ('mutee','mutee@gmail.com','{bcrypt}$2a$10$qeS0HEh7urweMojsnwNAR.vcXJeXR1UcMRZ2WcGQl9YeuspUdgF.q','96773736075','Yemen','simple token'),
 ('mutee ghalibe','mutee@muteealjabri.com','{bcrypt}$2a$10$qeS0HEh7urweMojsnwNAR.vcXJeXR1UcMRZ2WcGQl9YeuspUdgF.q','96773736075','Yemen','simple token'),
 ('info','info@muteealjabri.com','{bcrypt}$2a$10$qeS0HEh7urweMojsnwNAR.vcXJeXR1UcMRZ2WcGQl9YeuspUdgF.q','96773736075','Yemen','simple token');


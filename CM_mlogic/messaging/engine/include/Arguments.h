/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _ARGUMENTS_H
#define _ARGUMENTS_H

#include <vector>
#include <string>
#include <strstream>

class Arguments
{
	private:

		// Vector of the arguments that take spaces.
		static std::vector<std::string> s_spaceArgs;

		// Vector of argument-value pairs.
		std::vector< std::pair<std::string, std::pair<std::string, bool> > > d_arguments;


		// explodes a delimited string into its tokens.
		static void ExplodeString(const std::string& str, std::vector<std::string>& tokens, char delimiter)
			throw(std::bad_alloc);

		// finds the index of the argument arg.
		int findArgument(const std::string& arg) const throw();

		//
		// convert(source, target)
		//   Converts a variable of type A into a variable of type B by passing
		//   it through a strstream.
		//
		template<class A, class B>
		static bool convert(const A& source, B& target) throw()
		{
			std::strstream ss;
			ss.clear();
			ss << source;
			ss >> target;
			return (!ss.bad() && !ss.fail());
		}


	public:

		static void setArgumentsWithSpaces(const std::string& args) 
			throw(std::bad_alloc); 

		Arguments(int argc, const char** argv) 
			throw(std::bad_alloc); 	

		unsigned int size() const throw(); 

		bool has(const std::string& arg) const throw(std::bad_alloc);
		
		template<class A, class B> bool get
		(const std::string& arg, A& value, const B& default_value) const 
		throw(std::bad_alloc)
		{
			int index = findArgument(arg);

			if (index == -1) {
				value = default_value;
				return false;
			}

			else 
			{
				bool ret = convert(d_arguments[index].second.first, value);
				if (!ret) 
					value = default_value;
				return ret;
			}
		}


		
		void debug() const;
		

};

#endif 
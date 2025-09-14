package egovframework.jkkang.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.jkkang.dto.SelectMemberDTO;
import egovframework.jkkang.service.eGovWebSquareService;
import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

@Service("eGovWebSquareService")
public class eGovWebSquareServiceImpl extends EgovAbstractServiceImpl
											implements eGovWebSquareService {
	// TODO mybatis 사용
	@Resource(name="sampleMapper")
	SampleMapper sampleDao; 
	
	@Override
	public Map getUserInfo() throws Exception {
		
		System.out.println("Debug> eGovWebSquareServiceImpl.getUserInfo() is called...");
		System.out.println("###############");
		
		return sampleDao.getUserInfo();
	}

	@Override
	public List selectCodeList(Map param) throws Exception {
		
		System.out.println("Debug> eGovWebSquareServiceImpl.selectCodeList() is called...");
		
		return sampleDao.selectCodeList(param);
	}

	
	/**
	 * com.inswave.edu.dao.trainingDao.getUserInfo
	 * @return
	 * @throws Exception
	 */
//	public Map getUserInfo() throws Exception{
//		return sqlSession.selectOne(NS + "getUserInfo"); 
//	}
		
	/**
	 * com.inswave.edu.dao.trainingDao.selectMember
	 * @return
	 * @throws Exception
	 */
//	public List selectMember(SelectMemberDTO param) throws Exception{
//		return sqlSession.selectList(NS + "selectMember", param); 
//	}
		
	/**
	 * com.inswave.edu.dao.trainingDao.selectCodeList
	 * @return
	 * @throws Exception
	 */
//	public List selectCodeList(Map param) throws Exception{
//		return sqlSession.selectList(NS + "selectCodeList", param);
//	}
	
	
	
	
	
	
	
}
